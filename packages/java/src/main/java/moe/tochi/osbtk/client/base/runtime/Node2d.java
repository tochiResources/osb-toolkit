package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node2dAPI;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.ChannelAxis;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.Node2dBoundsRequest;
import moe.tochi.osbtk.model.Node2dClearRequest;
import moe.tochi.osbtk.model.Node2dCommandRequest;
import moe.tochi.osbtk.model.Node2dConfigureRequest;
import moe.tochi.osbtk.model.Node2dInfo;
import moe.tochi.osbtk.model.Node2dLoopRequest;
import moe.tochi.osbtk.model.Node2dNameRequest;
import moe.tochi.osbtk.model.Node2dOrientationRequest;
import moe.tochi.osbtk.model.Node2dParameterCommandRequest;
import moe.tochi.osbtk.model.Node2dRequest;
import moe.tochi.osbtk.model.Node2dScalarCommandRequest;
import moe.tochi.osbtk.model.Node2dState;
import moe.tochi.osbtk.model.Node2dTriggerRequest;
import moe.tochi.osbtk.model.Node2dVectorCommandRequest;
import moe.tochi.osbtk.model.Object2dRequest;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.model.Object2dTimeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.ParameterType;
import moe.tochi.osbtk.model.SpriteCommandStats;
import moe.tochi.osbtk.model.SpriteCommandsResult;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.Node2dBoundsOptions;
import moe.tochi.osbtk.client.Node2dClearOptions;
import moe.tochi.osbtk.client.Node2dCommandOptions;
import moe.tochi.osbtk.client.Node2dConfigureOptions;
import moe.tochi.osbtk.client.Node2dLoopOptions;
import moe.tochi.osbtk.client.Node2dNameOptions;
import moe.tochi.osbtk.client.Node2dOrientationOptions;
import moe.tochi.osbtk.client.Node2dParameterCommandOptions;
import moe.tochi.osbtk.client.Node2dScalarCommandOptions;
import moe.tochi.osbtk.client.Node2dTriggerOptions;
import moe.tochi.osbtk.client.Node2dVectorCommandOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import moe.tochi.osbtk.client.Object2dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Node2d` base client.
 */
public abstract class Node2d extends Object2d implements AutoCloseable {
    private final Node2dAPI api;

    /**
     * Creates a Node2d base client.
     *
     * @param configuration the client configuration
     * @param api the Node2d API
     * @param value the bound runtime value model
     */
    protected Node2d(ApiClient configuration, Node2dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Object2dAPI(configuration), value);
        this.clientConfiguration = configuration;
        this.api = api;
        this.value = value;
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
     * Append an additive-blend parameter command to the 2d node.
     */
    public void additive() throws ApiException {
        additive(Node2dParameterCommandOptions.builder().build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        additive(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     */
    public void additive(Node2dParameterCommandOptions options) throws ApiException {
        api.additive(new Node2dParameterCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append an anchor command to the 2d node.
     */
    public void anchor() throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 start) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 start) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param options A vector command request for a 2D node.
     */
    public void anchor(Node2dVectorCommandOptions options) throws ApiException {
        api.anchor(new Node2dVectorCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     */
    public void anchorX() throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void anchorX(Node2dScalarCommandOptions options) throws ApiException {
        api.anchorX(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     */
    public void anchorY() throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void anchorY(Node2dScalarCommandOptions options) throws ApiException {
        api.anchorY(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Remove all commands from the 2d node.
     *
     * @return Remove all commands from the 2d node.
     */
    public boolean clearAllCommands() throws ApiException {
        return clearAllCommands(Node2dClearOptions.builder().build());
    }

    /**
     * Remove all commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @return Remove all commands from the 2d node.
     */
    public boolean clearAllCommands(Boolean cleanCut) throws ApiException {
        return clearAllCommands(Node2dClearOptions.builder().cleanCut(cleanCut).build());
    }

    /**
     * Remove all commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     *
     * @return Remove all commands from the 2d node.
     */
    public boolean clearAllCommands(Boolean cleanCut, Double fromTime) throws ApiException {
        return clearAllCommands(Node2dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).build());
    }

    /**
     * Remove all commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     *
     * @return Remove all commands from the 2d node.
     */
    public boolean clearAllCommands(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind) throws ApiException {
        return clearAllCommands(Node2dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).kind(kind).build());
    }

    /**
     * Remove all commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     * @param toTime The range end in milliseconds.
     *
     * @return Remove all commands from the 2d node.
     */
    public boolean clearAllCommands(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind, Double toTime) throws ApiException {
        return clearAllCommands(Node2dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).kind(kind).toTime(toTime).build());
    }

    /**
     * Remove all commands from the 2d node.
     *
     * @param options A node command-clear request.
     *
     * @return Remove all commands from the 2d node.
     */
    public boolean clearAllCommands(Node2dClearOptions options) throws ApiException {
        return api.clearAllCommands(new Node2dClearRequest()
            .cleanCut(options.cleanCut)
            .fromTime(options.fromTime)
            .kind(options.kind)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .toTime(options.toTime)).getValue();
    }

    /**
     * Clear matching commands from the 2d node.
     *
     * @return Clear matching commands from the 2d node.
     */
    public boolean clearCommands() throws ApiException {
        return clearCommands(Node2dClearOptions.builder().build());
    }

    /**
     * Clear matching commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @return Clear matching commands from the 2d node.
     */
    public boolean clearCommands(Boolean cleanCut) throws ApiException {
        return clearCommands(Node2dClearOptions.builder().cleanCut(cleanCut).build());
    }

    /**
     * Clear matching commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     *
     * @return Clear matching commands from the 2d node.
     */
    public boolean clearCommands(Boolean cleanCut, Double fromTime) throws ApiException {
        return clearCommands(Node2dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).build());
    }

    /**
     * Clear matching commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     *
     * @return Clear matching commands from the 2d node.
     */
    public boolean clearCommands(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind) throws ApiException {
        return clearCommands(Node2dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).kind(kind).build());
    }

    /**
     * Clear matching commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     * @param toTime The range end in milliseconds.
     *
     * @return Clear matching commands from the 2d node.
     */
    public boolean clearCommands(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind, Double toTime) throws ApiException {
        return clearCommands(Node2dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).kind(kind).toTime(toTime).build());
    }

    /**
     * Clear matching commands from the 2d node.
     *
     * @param options A node command-clear request.
     *
     * @return Clear matching commands from the 2d node.
     */
    public boolean clearCommands(Node2dClearOptions options) throws ApiException {
        return api.clearCommands(new Node2dClearRequest()
            .cleanCut(options.cleanCut)
            .fromTime(options.fromTime)
            .kind(options.kind)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .toTime(options.toTime)).getValue();
    }

    /**
     * Append a transform command to the 2d node.
     */
    public void command() throws ApiException {
        command(Node2dCommandOptions.builder().build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void command(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue start) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue start) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue start) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue start, CommandValue end) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end, ParameterType parameter) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end, ParameterType parameter) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue start, CommandValue end, ParameterType parameter) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     * @param kind The command kind.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end, ParameterType parameter, StoryboardCommandKind kind) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).kind(kind).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     * @param kind The command kind.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end, ParameterType parameter, StoryboardCommandKind kind) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).kind(kind).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     * @param kind The command kind.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue start, CommandValue end, ParameterType parameter, StoryboardCommandKind kind) throws ApiException {
        command(Node2dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).kind(kind).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param options A 2D node command request (also used by scene-embedded nodes).
     */
    public void command(Node2dCommandOptions options) throws ApiException {
        api.command(new Node2dCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .kind(options.kind)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Return command statistics for the 2d node.
     *
     * @return Return command statistics for the 2d node.
     */
    public moe.tochi.osbtk.model.SpriteCommandStats commandStats() throws ApiException {
        return api.commandStats(new Node2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Return the 2d node's commands, loops and triggers.
     *
     * @return Return the 2d node's commands, loops and triggers.
     */
    public moe.tochi.osbtk.model.SpriteCommandsResult commands() throws ApiException {
        return api.commands(new Node2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Configure the 2d node's state and flags and return its information.
     *
     * @param options Update a 2D node's state and flags.
     *
     * @return Configure the 2d node's state and flags and return its information.
     */
    public moe.tochi.osbtk.model.Node2dInfo configure(Node2dConfigureOptions options) throws ApiException {
        return api.configure(new Node2dConfigureRequest()
            .anchor(options.anchor)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .exclude(options.exclude)
            .flipH(options.flipH)
            .flipV(options.flipV)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .opacity(options.opacity)
            .origin(options.origin)
            .position(options.position)
            .rotation(options.rotation)
            .scale(options.scale));
    }

    /**
     * Close the most recent loop or trigger command group on the 2d node.
     */
    public void endGroup() throws ApiException {
        api.endGroup(new Node2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     */
    public void flipH() throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipH(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     */
    public void flipH(Node2dParameterCommandOptions options) throws ApiException {
        api.flipH(new Node2dParameterCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     */
    public void flipV() throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipV(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     */
    public void flipV(Node2dParameterCommandOptions options) throws ApiException {
        api.flipV(new Node2dParameterCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     *
     * @return Check whether the 2d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Vector3 size, Double time) throws ApiException {
        return inScreenBounds(Node2dBoundsOptions.builder().size(size).time(time).build());
    }

    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     * @param bounds A custom bounds rectangle.
     *
     * @return Check whether the 2d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Vector3 size, Double time, Box2 bounds) throws ApiException {
        return inScreenBounds(Node2dBoundsOptions.builder().size(size).time(time).bounds(bounds).build());
    }

    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     * @param bounds A custom bounds rectangle.
     * @param originOffset An additional origin offset.
     *
     * @return Check whether the 2d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Vector3 size, Double time, Box2 bounds, Vector2 originOffset) throws ApiException {
        return inScreenBounds(Node2dBoundsOptions.builder().size(size).time(time).bounds(bounds).originOffset(originOffset).build());
    }

    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param options A node screen-bounds query.
     *
     * @return Check whether the 2d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Node2dBoundsOptions options) throws ApiException {
        return api.inScreenBounds(new Node2dBoundsRequest()
            .bounds(options.bounds)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .originOffset(options.originOffset)
            .size(options.size)
            .time(options.time)).getValue();
    }

    /**
     * Return the 2d node's identity, hierarchy and transform information.
     *
     * @return Return the 2d node's identity, hierarchy and transform information.
     */
    public moe.tochi.osbtk.model.Node2dInfo info() throws ApiException {
        return api.info(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Append a move command to the 2d node.
     */
    public void move() throws ApiException {
        move(Node2dVectorCommandOptions.builder().build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void move(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 start) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 start) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param options A vector command request for a 2D node.
     */
    public void move(Node2dVectorCommandOptions options) throws ApiException {
        api.move(new Node2dVectorCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a horizontal move command to the 2d node.
     */
    public void moveX() throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void moveX(Node2dScalarCommandOptions options) throws ApiException {
        api.moveX(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a vertical move command to the 2d node.
     */
    public void moveY() throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void moveY(Node2dScalarCommandOptions options) throws ApiException {
        api.moveY(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     */
    public void orientation() throws ApiException {
        orientation(Node2dOrientationOptions.builder().build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector4 start) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector4 start) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector4 start) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector4 start, Vector4 end) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector4 start, Vector4 end) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector4 start, Vector4 end) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     * @param lockedAxes The axes locked during quaternion interpolation.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector4 start, Vector4 end, List<ChannelAxis> lockedAxes) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).lockedAxes(lockedAxes).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     * @param lockedAxes The axes locked during quaternion interpolation.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector4 start, Vector4 end, List<ChannelAxis> lockedAxes) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).lockedAxes(lockedAxes).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     * @param lockedAxes The axes locked during quaternion interpolation.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector4 start, Vector4 end, List<ChannelAxis> lockedAxes) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).lockedAxes(lockedAxes).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param options An orientation command request for a 2D node using quaternion interpolation.
     */
    public void orientation(Node2dOrientationOptions options) throws ApiException {
        api.orientation(new Node2dOrientationRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .lockedAxes(options.lockedAxes)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Sample the 2d node's orientation quaternion at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d node's orientation quaternion at a time.
     */
    public moe.tochi.osbtk.model.Vector4 orientationAt(Double time) throws ApiException {
        return orientationAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d node's orientation quaternion at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2d node's orientation quaternion at a time.
     */
    public moe.tochi.osbtk.model.Vector4 orientationAt(Object2dTimeOptions options) throws ApiException {
        return api.orientationAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a parameter command to the 2d node.
     */
    public void parameter() throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     */
    public void parameter(Node2dParameterCommandOptions options) throws ApiException {
        api.parameter(new Node2dParameterCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a rotation command to the 2d node.
     */
    public void rotate() throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void rotate(Node2dScalarCommandOptions options) throws ApiException {
        api.rotate(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     */
    public void rotateX() throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void rotateX(Node2dScalarCommandOptions options) throws ApiException {
        api.rotateX(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     */
    public void rotateY() throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void rotateY(Node2dScalarCommandOptions options) throws ApiException {
        api.rotateY(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a uniform scale command to the 2d node.
     */
    public void scale() throws ApiException {
        scale(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void scale(Node2dScalarCommandOptions options) throws ApiException {
        api.scale(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a per-axis scale command to the 2d node.
     */
    public void scaleVec() throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 start) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 start) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param options A vector command request for a 2D node.
     */
    public void scaleVec(Node2dVectorCommandOptions options) throws ApiException {
        api.scaleVec(new Node2dVectorCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append an X-axis scale command to the 2d node.
     */
    public void scaleX() throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void scaleX(Node2dScalarCommandOptions options) throws ApiException {
        api.scaleX(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     */
    public void scaleY() throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     */
    public void scaleY(Node2dScalarCommandOptions options) throws ApiException {
        api.scaleY(new Node2dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Set the 2d node's display name.
     */
    public void setName() throws ApiException {
        setName(Node2dNameOptions.builder().build());
    }

    /**
     * Set the 2d node's display name.
     *
     * @param name The new display name.
     */
    public void setName(String name) throws ApiException {
        setName(Node2dNameOptions.builder().name(name).build());
    }

    /**
     * Set the 2d node's display name.
     *
     * @param options A node name update request.
     */
    public void setName(Node2dNameOptions options) throws ApiException {
        api.setName(new Node2dNameRequest()
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Start a loop command group on the 2d node.
     */
    public void startLoopGroup() throws ApiException {
        startLoopGroup(Node2dLoopOptions.builder().build());
    }

    /**
     * Start a loop command group on the 2d node.
     *
     * @param count The number of iterations.
     */
    public void startLoopGroup(Double count) throws ApiException {
        startLoopGroup(Node2dLoopOptions.builder().count(count).build());
    }

    /**
     * Start a loop command group on the 2d node.
     *
     * @param count The number of iterations.
     * @param startTime The loop start time in milliseconds.
     */
    public void startLoopGroup(Double count, Double startTime) throws ApiException {
        startLoopGroup(Node2dLoopOptions.builder().count(count).startTime(startTime).build());
    }

    /**
     * Start a loop command group on the 2d node.
     *
     * @param options A node loop-group start request.
     */
    public void startLoopGroup(Node2dLoopOptions options) throws ApiException {
        api.startLoopGroup(new Node2dLoopRequest()
            .count(options.count)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Start a trigger command group on the 2d node.
     */
    public void startTriggerGroup() throws ApiException {
        startTriggerGroup(Node2dTriggerOptions.builder().build());
    }

    /**
     * Start a trigger command group on the 2d node.
     *
     * @param endTime The trigger end time in milliseconds.
     */
    public void startTriggerGroup(Double endTime) throws ApiException {
        startTriggerGroup(Node2dTriggerOptions.builder().endTime(endTime).build());
    }

    /**
     * Start a trigger command group on the 2d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     */
    public void startTriggerGroup(Double endTime, Integer group) throws ApiException {
        startTriggerGroup(Node2dTriggerOptions.builder().endTime(endTime).group(group).build());
    }

    /**
     * Start a trigger command group on the 2d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     * @param name The trigger name.
     */
    public void startTriggerGroup(Double endTime, Integer group, String name) throws ApiException {
        startTriggerGroup(Node2dTriggerOptions.builder().endTime(endTime).group(group).name(name).build());
    }

    /**
     * Start a trigger command group on the 2d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     * @param name The trigger name.
     * @param startTime The trigger start time in milliseconds.
     */
    public void startTriggerGroup(Double endTime, Integer group, String name, Double startTime) throws ApiException {
        startTriggerGroup(Node2dTriggerOptions.builder().endTime(endTime).group(group).name(name).startTime(startTime).build());
    }

    /**
     * Start a trigger command group on the 2d node.
     *
     * @param options A node trigger-group start request.
     */
    public void startTriggerGroup(Node2dTriggerOptions options) throws ApiException {
        api.startTriggerGroup(new Node2dTriggerRequest()
            .endTime(options.endTime)
            .group(options.group)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Sample the 2d node's transform and object state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d node's transform and object state at a time.
     */
    public moe.tochi.osbtk.model.Node2dState stateAt(Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d node's transform and object state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return Sample the 2d node's transform and object state at a time.
     */
    public moe.tochi.osbtk.model.Node2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api.stateAt(new Object2dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node2d.class, this.value))
            .time(options.time));
    }
}
