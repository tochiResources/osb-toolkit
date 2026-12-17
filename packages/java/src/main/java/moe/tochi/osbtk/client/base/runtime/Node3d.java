package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node3dAPI;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.ChannelAxis;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.Node3dBoundsRequest;
import moe.tochi.osbtk.model.Node3dClearRequest;
import moe.tochi.osbtk.model.Node3dCommandRequest;
import moe.tochi.osbtk.model.Node3dConfigureRequest;
import moe.tochi.osbtk.model.Node3dInfo;
import moe.tochi.osbtk.model.Node3dLoopRequest;
import moe.tochi.osbtk.model.Node3dNameRequest;
import moe.tochi.osbtk.model.Node3dOrientationRequest;
import moe.tochi.osbtk.model.Node3dParameterCommandRequest;
import moe.tochi.osbtk.model.Node3dRequest;
import moe.tochi.osbtk.model.Node3dScalarCommandRequest;
import moe.tochi.osbtk.model.Node3dState;
import moe.tochi.osbtk.model.Node3dTriggerRequest;
import moe.tochi.osbtk.model.Node3dVectorCommandRequest;
import moe.tochi.osbtk.model.Object3dRequest;
import moe.tochi.osbtk.model.Object3dStateRequest;
import moe.tochi.osbtk.model.Object3dTimeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.ParameterType;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.SpriteCommandStats;
import moe.tochi.osbtk.model.SpriteCommandsResult;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.Node3dBoundsOptions;
import moe.tochi.osbtk.client.Node3dClearOptions;
import moe.tochi.osbtk.client.Node3dCommandOptions;
import moe.tochi.osbtk.client.Node3dConfigureOptions;
import moe.tochi.osbtk.client.Node3dLoopOptions;
import moe.tochi.osbtk.client.Node3dNameOptions;
import moe.tochi.osbtk.client.Node3dOrientationOptions;
import moe.tochi.osbtk.client.Node3dParameterCommandOptions;
import moe.tochi.osbtk.client.Node3dScalarCommandOptions;
import moe.tochi.osbtk.client.Node3dTriggerOptions;
import moe.tochi.osbtk.client.Node3dVectorCommandOptions;
import moe.tochi.osbtk.client.Object3dStateOptions;
import moe.tochi.osbtk.client.Object3dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Node3d` base client.
 */
public abstract class Node3d extends Object3d implements AutoCloseable {
    private final Node3dAPI api;

    /**
     * Creates a Node3d base client.
     *
     * @param configuration the client configuration
     * @param api the Node3d API
     * @param value the bound runtime value model
     */
    protected Node3d(ApiClient configuration, Node3dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Object3dAPI(configuration), value);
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
     * Append an additive-blend parameter command to the 3d node.
     */
    public void additive() throws ApiException {
        additive(Node3dParameterCommandOptions.builder().build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        additive(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     */
    public void additive(Node3dParameterCommandOptions options) throws ApiException {
        api.additive(new Node3dParameterCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append an anchor command to the 3d node.
     */
    public void anchor() throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector3 start) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector3 start) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector3 start) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector3 start, Vector3 end) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector3 start, Vector3 end) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector3 start, Vector3 end) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     */
    public void anchor(Node3dVectorCommandOptions options) throws ApiException {
        api.anchor(new Node3dVectorCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     */
    public void anchorX() throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void anchorX(Node3dScalarCommandOptions options) throws ApiException {
        api.anchorX(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     */
    public void anchorY() throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void anchorY(Node3dScalarCommandOptions options) throws ApiException {
        api.anchorY(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     */
    public void anchorZ() throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchorZ(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchorZ(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void anchorZ(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void anchorZ(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void anchorZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void anchorZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void anchorZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void anchorZ(Node3dScalarCommandOptions options) throws ApiException {
        api.anchorZ(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Remove all commands from the 3d node.
     *
     * @return Remove all commands from the 3d node.
     */
    public boolean clearAllCommands() throws ApiException {
        return clearAllCommands(Node3dClearOptions.builder().build());
    }

    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @return Remove all commands from the 3d node.
     */
    public boolean clearAllCommands(Boolean cleanCut) throws ApiException {
        return clearAllCommands(Node3dClearOptions.builder().cleanCut(cleanCut).build());
    }

    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     *
     * @return Remove all commands from the 3d node.
     */
    public boolean clearAllCommands(Boolean cleanCut, Double fromTime) throws ApiException {
        return clearAllCommands(Node3dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).build());
    }

    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     *
     * @return Remove all commands from the 3d node.
     */
    public boolean clearAllCommands(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind) throws ApiException {
        return clearAllCommands(Node3dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).kind(kind).build());
    }

    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     * @param toTime The range end in milliseconds.
     *
     * @return Remove all commands from the 3d node.
     */
    public boolean clearAllCommands(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind, Double toTime) throws ApiException {
        return clearAllCommands(Node3dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).kind(kind).toTime(toTime).build());
    }

    /**
     * Remove all commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @return Remove all commands from the 3d node.
     */
    public boolean clearAllCommands(Node3dClearOptions options) throws ApiException {
        return api.clearAllCommands(new Node3dClearRequest()
            .cleanCut(options.cleanCut)
            .fromTime(options.fromTime)
            .kind(options.kind)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .toTime(options.toTime)).getValue();
    }

    /**
     * Clear matching commands from the 3d node.
     *
     * @return Clear matching commands from the 3d node.
     */
    public boolean clearCommands() throws ApiException {
        return clearCommands(Node3dClearOptions.builder().build());
    }

    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @return Clear matching commands from the 3d node.
     */
    public boolean clearCommands(Boolean cleanCut) throws ApiException {
        return clearCommands(Node3dClearOptions.builder().cleanCut(cleanCut).build());
    }

    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     *
     * @return Clear matching commands from the 3d node.
     */
    public boolean clearCommands(Boolean cleanCut, Double fromTime) throws ApiException {
        return clearCommands(Node3dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).build());
    }

    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     *
     * @return Clear matching commands from the 3d node.
     */
    public boolean clearCommands(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind) throws ApiException {
        return clearCommands(Node3dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).kind(kind).build());
    }

    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     * @param toTime The range end in milliseconds.
     *
     * @return Clear matching commands from the 3d node.
     */
    public boolean clearCommands(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind, Double toTime) throws ApiException {
        return clearCommands(Node3dClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).kind(kind).toTime(toTime).build());
    }

    /**
     * Clear matching commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @return Clear matching commands from the 3d node.
     */
    public boolean clearCommands(Node3dClearOptions options) throws ApiException {
        return api.clearCommands(new Node3dClearRequest()
            .cleanCut(options.cleanCut)
            .fromTime(options.fromTime)
            .kind(options.kind)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .toTime(options.toTime)).getValue();
    }

    /**
     * Append a transform command to the 3d node.
     */
    public void command() throws ApiException {
        command(Node3dCommandOptions.builder().build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void command(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue start) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue start) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue start) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue start, CommandValue end) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     */
    public void command(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end, ParameterType parameter) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     */
    public void command(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue start, CommandValue end, ParameterType parameter) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     */
    public void command(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue start, CommandValue end, ParameterType parameter) throws ApiException {
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a transform command to the 3d node.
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
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).kind(kind).build());
    }

    /**
     * Append a transform command to the 3d node.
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
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).kind(kind).build());
    }

    /**
     * Append a transform command to the 3d node.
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
        command(Node3dCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).parameter(parameter).kind(kind).build());
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param options A 3D node command request.
     */
    public void command(Node3dCommandOptions options) throws ApiException {
        api.command(new Node3dCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .kind(options.kind)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Return command statistics for the 3d node.
     *
     * @return Return command statistics for the 3d node.
     */
    public moe.tochi.osbtk.model.SpriteCommandStats commandStats() throws ApiException {
        return api.commandStats(new Node3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Return the 3d node's commands, loops and triggers.
     *
     * @return Return the 3d node's commands, loops and triggers.
     */
    public moe.tochi.osbtk.model.SpriteCommandsResult commands() throws ApiException {
        return api.commands(new Node3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Configure the 3d node's state and flags and return its information.
     *
     * @param options Update a 3D node's state and flags.
     *
     * @return Configure the 3d node's state and flags and return its information.
     */
    public moe.tochi.osbtk.model.Node3dInfo configure(Node3dConfigureOptions options) throws ApiException {
        return api.configure(new Node3dConfigureRequest()
            .commandSplitThreshold(options.commandSplitThreshold)
            .dimensions(options.dimensions)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .exclude(options.exclude)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .opacity(options.opacity)
            .orientation(options.orientation)
            .origin(options.origin)
            .pivot(options.pivot)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .sortIndex(options.sortIndex)
            .sorter(options.sorter)
            .texturePath(options.texturePath)
            .zDepth(options.zDepth));
    }

    /**
     * Sample the 3d node's dimensions at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d node's dimensions at a time.
     */
    public moe.tochi.osbtk.model.Vector3 dimensionsAt(Double time) throws ApiException {
        return dimensionsAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d node's dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d node's dimensions at a time.
     */
    public moe.tochi.osbtk.model.Vector3 dimensionsAt(Object3dTimeOptions options) throws ApiException {
        return api.dimensionsAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Close the most recent loop or trigger command group on the 3d node.
     */
    public void endGroup() throws ApiException {
        api.endGroup(new Node3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     */
    public void flipH() throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipH(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipH(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     */
    public void flipH(Node3dParameterCommandOptions options) throws ApiException {
        api.flipH(new Node3dParameterCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     */
    public void flipV() throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void flipV(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        flipV(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     */
    public void flipV(Node3dParameterCommandOptions options) throws ApiException {
        api.flipV(new Node3dParameterCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     *
     * @return Check whether the 3d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Vector3 size, Double time) throws ApiException {
        return inScreenBounds(Node3dBoundsOptions.builder().size(size).time(time).build());
    }

    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     * @param bounds A custom bounds rectangle.
     *
     * @return Check whether the 3d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Vector3 size, Double time, Box2 bounds) throws ApiException {
        return inScreenBounds(Node3dBoundsOptions.builder().size(size).time(time).bounds(bounds).build());
    }

    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     * @param bounds A custom bounds rectangle.
     * @param originOffset An additional origin offset.
     *
     * @return Check whether the 3d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Vector3 size, Double time, Box2 bounds, Vector2 originOffset) throws ApiException {
        return inScreenBounds(Node3dBoundsOptions.builder().size(size).time(time).bounds(bounds).originOffset(originOffset).build());
    }

    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param options A node screen-bounds query in 3D.
     *
     * @return Check whether the 3d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Node3dBoundsOptions options) throws ApiException {
        return api.inScreenBounds(new Node3dBoundsRequest()
            .bounds(options.bounds)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .originOffset(options.originOffset)
            .size(options.size)
            .time(options.time)).getValue();
    }

    /**
     * Return the 3d node's identity, hierarchy and transform information.
     *
     * @return Return the 3d node's identity, hierarchy and transform information.
     */
    public moe.tochi.osbtk.model.Node3dInfo info() throws ApiException {
        return api.info(new Object3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Append a move command to the 3d node.
     */
    public void move() throws ApiException {
        move(Node3dVectorCommandOptions.builder().build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void move(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector3 start) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector3 start) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector3 start) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector3 start, Vector3 end) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector3 start, Vector3 end) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector3 start, Vector3 end) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     */
    public void move(Node3dVectorCommandOptions options) throws ApiException {
        api.move(new Node3dVectorCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a horizontal move command to the 3d node.
     */
    public void moveX() throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void moveX(Node3dScalarCommandOptions options) throws ApiException {
        api.moveX(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a vertical move command to the 3d node.
     */
    public void moveY() throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void moveY(Node3dScalarCommandOptions options) throws ApiException {
        api.moveY(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Z-axis move command to the 3d node.
     */
    public void moveZ() throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void moveZ(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void moveZ(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void moveZ(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void moveZ(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void moveZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void moveZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void moveZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void moveZ(Node3dScalarCommandOptions options) throws ApiException {
        api.moveZ(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     */
    public void orientation() throws ApiException {
        orientation(Node3dOrientationOptions.builder().build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector4 start) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector4 start) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector4 start) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector4 start, Vector4 end) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector4 start, Vector4 end) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector4 start, Vector4 end) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     * @param lockedAxes The axes locked during quaternion interpolation.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector4 start, Vector4 end, List<ChannelAxis> lockedAxes) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).lockedAxes(lockedAxes).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     * @param lockedAxes The axes locked during quaternion interpolation.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector4 start, Vector4 end, List<ChannelAxis> lockedAxes) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).lockedAxes(lockedAxes).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     * @param lockedAxes The axes locked during quaternion interpolation.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector4 start, Vector4 end, List<ChannelAxis> lockedAxes) throws ApiException {
        orientation(Node3dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).lockedAxes(lockedAxes).build());
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param options An orientation command request for a 3D node using quaternion interpolation.
     */
    public void orientation(Node3dOrientationOptions options) throws ApiException {
        api.orientation(new Node3dOrientationRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .lockedAxes(options.lockedAxes)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Sample the 3d node's orientation quaternion at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d node's orientation quaternion at a time.
     */
    public moe.tochi.osbtk.model.Vector4 orientationAt(Double time) throws ApiException {
        return orientationAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d node's orientation quaternion at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d node's orientation quaternion at a time.
     */
    public moe.tochi.osbtk.model.Vector4 orientationAt(Object3dTimeOptions options) throws ApiException {
        return api.orientationAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a parameter command to the 3d node.
     */
    public void parameter() throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     */
    public void parameter(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter, Double start, Double end) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).start(start).end(end).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     */
    public void parameter(Node3dParameterCommandOptions options) throws ApiException {
        api.parameter(new Node3dParameterCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a rotation command to the 3d node.
     */
    public void rotate() throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void rotate(Node3dScalarCommandOptions options) throws ApiException {
        api.rotate(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     */
    public void rotateX() throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void rotateX(Node3dScalarCommandOptions options) throws ApiException {
        api.rotateX(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     */
    public void rotateY() throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void rotateY(Node3dScalarCommandOptions options) throws ApiException {
        api.rotateY(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     */
    public void rotateZ() throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotateZ(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotateZ(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void rotateZ(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void rotateZ(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void rotateZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void rotateZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void rotateZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void rotateZ(Node3dScalarCommandOptions options) throws ApiException {
        api.rotateZ(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a uniform scale command to the 3d node.
     */
    public void scale() throws ApiException {
        scale(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void scale(Node3dScalarCommandOptions options) throws ApiException {
        api.scale(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a per-axis scale command to the 3d node.
     */
    public void scaleVec() throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector3 start) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector3 start) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector3 start) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector3 start, Vector3 end) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector3 start, Vector3 end) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector3 start, Vector3 end) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     */
    public void scaleVec(Node3dVectorCommandOptions options) throws ApiException {
        api.scaleVec(new Node3dVectorCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append an X-axis scale command to the 3d node.
     */
    public void scaleX() throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void scaleX(Node3dScalarCommandOptions options) throws ApiException {
        api.scaleX(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     */
    public void scaleY() throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void scaleY(Node3dScalarCommandOptions options) throws ApiException {
        api.scaleY(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     */
    public void scaleZ() throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleZ(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleZ(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     */
    public void scaleZ(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void scaleZ(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void scaleZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     */
    public void scaleZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     */
    public void scaleZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     */
    public void scaleZ(Node3dScalarCommandOptions options) throws ApiException {
        api.scaleZ(new Node3dScalarCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Set the 3d node's display name.
     */
    public void setName() throws ApiException {
        setName(Node3dNameOptions.builder().build());
    }

    /**
     * Set the 3d node's display name.
     *
     * @param name The new display name.
     */
    public void setName(String name) throws ApiException {
        setName(Node3dNameOptions.builder().name(name).build());
    }

    /**
     * Set the 3d node's display name.
     *
     * @param options A 3D node name update request.
     */
    public void setName(Node3dNameOptions options) throws ApiException {
        api.setName(new Node3dNameRequest()
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Start a loop command group on the 3d node.
     */
    public void startLoopGroup() throws ApiException {
        startLoopGroup(Node3dLoopOptions.builder().build());
    }

    /**
     * Start a loop command group on the 3d node.
     *
     * @param count The number of iterations.
     */
    public void startLoopGroup(Double count) throws ApiException {
        startLoopGroup(Node3dLoopOptions.builder().count(count).build());
    }

    /**
     * Start a loop command group on the 3d node.
     *
     * @param count The number of iterations.
     * @param startTime The loop start time in milliseconds.
     */
    public void startLoopGroup(Double count, Double startTime) throws ApiException {
        startLoopGroup(Node3dLoopOptions.builder().count(count).startTime(startTime).build());
    }

    /**
     * Start a loop command group on the 3d node.
     *
     * @param options A 3D node loop-group start request.
     */
    public void startLoopGroup(Node3dLoopOptions options) throws ApiException {
        api.startLoopGroup(new Node3dLoopRequest()
            .count(options.count)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Start a trigger command group on the 3d node.
     */
    public void startTriggerGroup() throws ApiException {
        startTriggerGroup(Node3dTriggerOptions.builder().build());
    }

    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     */
    public void startTriggerGroup(Double endTime) throws ApiException {
        startTriggerGroup(Node3dTriggerOptions.builder().endTime(endTime).build());
    }

    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     */
    public void startTriggerGroup(Double endTime, Integer group) throws ApiException {
        startTriggerGroup(Node3dTriggerOptions.builder().endTime(endTime).group(group).build());
    }

    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     * @param name The trigger name.
     */
    public void startTriggerGroup(Double endTime, Integer group, String name) throws ApiException {
        startTriggerGroup(Node3dTriggerOptions.builder().endTime(endTime).group(group).name(name).build());
    }

    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     * @param name The trigger name.
     * @param startTime The trigger start time in milliseconds.
     */
    public void startTriggerGroup(Double endTime, Integer group, String name, Double startTime) throws ApiException {
        startTriggerGroup(Node3dTriggerOptions.builder().endTime(endTime).group(group).name(name).startTime(startTime).build());
    }

    /**
     * Start a trigger command group on the 3d node.
     *
     * @param options A 3D node trigger-group start request.
     */
    public void startTriggerGroup(Node3dTriggerOptions options) throws ApiException {
        api.startTriggerGroup(new Node3dTriggerRequest()
            .endTime(options.endTime)
            .group(options.group)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Sample the 3d node's transform and object state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d node's transform and object state at a time.
     */
    public moe.tochi.osbtk.model.Node3dState stateAt(Double time) throws ApiException {
        return stateAt(Object3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d node's transform and object state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @return Sample the 3d node's transform and object state at a time.
     */
    public moe.tochi.osbtk.model.Node3dState stateAt(Object3dStateOptions options) throws ApiException {
        return api.stateAt(new Object3dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node3d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 3d node's world dimensions at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d node's world dimensions at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldDimensionsAt(Double time) throws ApiException {
        return worldDimensionsAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d node's world dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d node's world dimensions at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldDimensionsAt(Object3dTimeOptions options) throws ApiException {
        return api.worldDimensionsAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d node's world depth at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d node's world depth at a time.
     */
    public double worldZDepthAt(Double time) throws ApiException {
        return worldZDepthAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d node's world depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d node's world depth at a time.
     */
    public double worldZDepthAt(Object3dTimeOptions options) throws ApiException {
        return api.worldZDepthAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d node's local depth at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d node's local depth at a time.
     */
    public double zDepthAt(Double time) throws ApiException {
        return zDepthAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d node's local depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d node's local depth at a time.
     */
    public double zDepthAt(Object3dTimeOptions options) throws ApiException {
        return api.zDepthAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }
}
