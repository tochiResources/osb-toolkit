package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node2dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.ChannelAxis;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.LODSpriteInfo;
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
import moe.tochi.osbtk.model.Node2dToggleCommandRequest;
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
import moe.tochi.osbtk.client.Node2dToggleCommandOptions;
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
     * Toggle additive blending on to the 2d node.
     *
     * @param time The time the toggle starts in milliseconds.
     */
    public void additive(Double time) throws ApiException {
        additive(Node2dToggleCommandOptions.builder().startTime(time).endTime(time).build());
    }

    /**
     * Toggle additive blending on to the 2d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     */
    public void additive(Double startTime, Double endTime) throws ApiException {
        additive(Node2dToggleCommandOptions.builder().startTime(startTime).endTime(endTime).build());
    }

    /**
     * Toggle additive blending on to the 2d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     */
    public void additive(Node2dToggleCommandOptions options) throws ApiException {
        api.additive(new Node2dToggleCommandRequest()
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     */
    public double additiveEasingAt(Double time) throws ApiException {
        return additiveEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     */
    public double additiveEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.additiveEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchor The starting vector value.
     */
    public void anchor(Double time, Vector2 anchor) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().startTime(time).endTime(time).start(anchor).end(anchor).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     */
    public void anchor(Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        anchor(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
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
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     */
    public double anchorEasingAt(Double time) throws ApiException {
        return anchorEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     */
    public double anchorEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.anchorEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorX The starting scalar value.
     */
    public void anchorX(Double time, Double anchorX) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(anchorX).end(anchorX).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     */
    public void anchorX(Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startAnchorX).end(endAnchorX).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorX).end(endAnchorX).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorX).end(endAnchorX).build());
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorX).end(endAnchorX).build());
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
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     */
    public double anchorXEasingAt(Double time) throws ApiException {
        return anchorXEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     */
    public double anchorXEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.anchorXEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorY The starting scalar value.
     */
    public void anchorY(Double time, Double anchorY) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(anchorY).end(anchorY).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     */
    public void anchorY(Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startAnchorY).end(endAnchorY).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorY).end(endAnchorY).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorY).end(endAnchorY).build());
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorY).end(endAnchorY).build());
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
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     */
    public double anchorYEasingAt(Double time) throws ApiException {
        return anchorYEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     */
    public double anchorYEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.anchorYEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Remove all commands from the 2d node.
     */
    public boolean clearAllCommands(Boolean cleanCut, Node2dClearOptions.Builder options) throws ApiException {
        return clearAllCommands(options.cleanCut(cleanCut).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Clear matching commands from the 2d node.
     */
    public boolean clearCommands(Boolean cleanCut, Node2dClearOptions.Builder options) throws ApiException {
        return clearCommands(options.cleanCut(cleanCut).build());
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
     *
     * @param kind The command kind.
     * @param time The command start time in milliseconds.
     * @param value The command's start value payload.
     */
    public void command(StoryboardCommandKind kind, Double time, CommandValue value) throws ApiException {
        command(Node2dCommandOptions.builder().kind(kind).startTime(time).endTime(time).start(value).end(value).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     */
    public void command(StoryboardCommandKind kind, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue) throws ApiException {
        command(Node2dCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     */
    public void command(StoryboardCommandKind kind, moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue) throws ApiException {
        command(Node2dCommandOptions.builder().kind(kind).easing(easing).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     */
    public void command(StoryboardCommandKind kind, moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue) throws ApiException {
        command(Node2dCommandOptions.builder().kind(kind).easing(easing).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     */
    public void command(StoryboardCommandKind kind, moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue) throws ApiException {
        command(Node2dCommandOptions.builder().kind(kind).easing(easing).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void command(StoryboardCommandKind kind, moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue, Node2dCommandOptions.Builder options) throws ApiException {
        command(options.kind(kind).easing(easing).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void command(StoryboardCommandKind kind, moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue, Node2dCommandOptions.Builder options) throws ApiException {
        command(options.kind(kind).easing(easing).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void command(StoryboardCommandKind kind, moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue, Node2dCommandOptions.Builder options) throws ApiException {
        command(options.kind(kind).easing(easing).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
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
     * Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 2D node's static configuration (the shared object configuration plus its origin).
     *
     * @return Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Node2dInfo configure(Node2dConfigureOptions options) throws ApiException {
        return api.configure(new Node2dConfigureRequest()
            .activeSpans(options.activeSpans)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .dofSprites(options.dofSprites)
            .effects(options.effects)
            .exclude(options.exclude)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .lodSprites(options.lodSprites)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .origin(options.origin));
    }

    /**
     * Close the most recent loop or trigger command group on the 2d node.
     */
    public void endGroup() throws ApiException {
        api.endGroup(new Node2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * @param time The time the toggle starts in milliseconds.
     */
    public void flipH(Double time) throws ApiException {
        flipH(Node2dToggleCommandOptions.builder().startTime(time).endTime(time).build());
    }

    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     */
    public void flipH(Double startTime, Double endTime) throws ApiException {
        flipH(Node2dToggleCommandOptions.builder().startTime(startTime).endTime(endTime).build());
    }

    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     */
    public void flipH(Node2dToggleCommandOptions options) throws ApiException {
        api.flipH(new Node2dToggleCommandRequest()
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     */
    public double flipHEasingAt(Double time) throws ApiException {
        return flipHEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     */
    public double flipHEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.flipHEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * @param time The time the toggle starts in milliseconds.
     */
    public void flipV(Double time) throws ApiException {
        flipV(Node2dToggleCommandOptions.builder().startTime(time).endTime(time).build());
    }

    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     */
    public void flipV(Double startTime, Double endTime) throws ApiException {
        flipV(Node2dToggleCommandOptions.builder().startTime(startTime).endTime(endTime).build());
    }

    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     */
    public void flipV(Node2dToggleCommandOptions options) throws ApiException {
        api.flipV(new Node2dToggleCommandRequest()
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     */
    public double flipVEasingAt(Double time) throws ApiException {
        return flipVEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     */
    public double flipVEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.flipVEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     *
     * @return Check whether the 2d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Double time, Vector3 size) throws ApiException {
        return inScreenBounds(Node2dBoundsOptions.builder().time(time).size(size).build());
    }

    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Check whether the 2d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Double time, Vector3 size, Node2dBoundsOptions.Builder options) throws ApiException {
        return inScreenBounds(options.time(time).size(size).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param position The starting vector value.
     */
    public void move(Double time, Vector2 position) throws ApiException {
        move(Node2dVectorCommandOptions.builder().startTime(time).endTime(time).start(position).end(position).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     */
    public void move(Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        move(Node2dVectorCommandOptions.builder().startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        move(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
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
     * Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     */
    public double moveEasingAt(Double time) throws ApiException {
        return moveEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     */
    public double moveEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.moveEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param x The starting scalar value.
     */
    public void moveX(Double time, Double x) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(x).end(x).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     */
    public void moveX(Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startX).end(endX).build());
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
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     */
    public double moveXEasingAt(Double time) throws ApiException {
        return moveXEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     */
    public double moveXEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.moveXEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param y The starting scalar value.
     */
    public void moveY(Double time, Double y) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(y).end(y).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     */
    public void moveY(Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startY).end(endY).build());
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
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     */
    public double moveYEasingAt(Double time) throws ApiException {
        return moveYEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     */
    public double moveYEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.moveYEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param orientation The starting orientation quaternion.
     */
    public void orientation(Double time, Vector4 orientation) throws ApiException {
        orientation(Node2dOrientationOptions.builder().startTime(time).endTime(time).start(orientation).end(orientation).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     */
    public void orientation(Double startTime, Double endTime, Vector4 startOrientation, Vector4 endOrientation) throws ApiException {
        orientation(Node2dOrientationOptions.builder().startTime(startTime).endTime(endTime).start(startOrientation).end(endOrientation).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector4 startOrientation, Vector4 endOrientation) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startOrientation).end(endOrientation).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector4 startOrientation, Vector4 endOrientation) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startOrientation).end(endOrientation).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector4 startOrientation, Vector4 endOrientation) throws ApiException {
        orientation(Node2dOrientationOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startOrientation).end(endOrientation).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void orientation(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector4 startOrientation, Vector4 endOrientation, Node2dOrientationOptions.Builder options) throws ApiException {
        orientation(options.easing(easing).startTime(startTime).endTime(endTime).start(startOrientation).end(endOrientation).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void orientation(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector4 startOrientation, Vector4 endOrientation, Node2dOrientationOptions.Builder options) throws ApiException {
        orientation(options.easing(easing).startTime(startTime).endTime(endTime).start(startOrientation).end(endOrientation).build());
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void orientation(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector4 startOrientation, Vector4 endOrientation, Node2dOrientationOptions.Builder options) throws ApiException {
        orientation(options.easing(easing).startTime(startTime).endTime(endTime).start(startOrientation).end(endOrientation).build());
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
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     */
    public double orientationEasingAt(Double time) throws ApiException {
        return orientationEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     */
    public double orientationEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.orientationEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(Double time, ParameterType parameter) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().startTime(time).endTime(time).parameter(parameter).build());
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        parameter(Node2dParameterCommandOptions.builder().startTime(startTime).endTime(endTime).parameter(parameter).build());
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
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     */
    public double parameterEasingAt(Double time) throws ApiException {
        return parameterEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     */
    public double parameterEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.parameterEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotation The starting scalar value.
     */
    public void rotate(Double time, Double rotation) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(rotation).end(rotation).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     */
    public void rotate(Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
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
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     */
    public double rotateEasingAt(Double time) throws ApiException {
        return rotateEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     */
    public double rotateEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.rotateEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationX The starting scalar value.
     */
    public void rotateX(Double time, Double rotationX) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(rotationX).end(rotationX).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     */
    public void rotateX(Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startRotationX).end(endRotationX).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationX).end(endRotationX).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationX).end(endRotationX).build());
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationX).end(endRotationX).build());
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
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     */
    public double rotateXEasingAt(Double time) throws ApiException {
        return rotateXEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     */
    public double rotateXEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.rotateXEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationY The starting scalar value.
     */
    public void rotateY(Double time, Double rotationY) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(rotationY).end(rotationY).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     */
    public void rotateY(Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startRotationY).end(endRotationY).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationY).end(endRotationY).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationY).end(endRotationY).build());
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationY).end(endRotationY).build());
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
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     */
    public double rotateYEasingAt(Double time) throws ApiException {
        return rotateYEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     */
    public double rotateYEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.rotateYEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting scalar value.
     */
    public void scale(Double time, Double scale) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(scale).end(scale).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     */
    public void scale(Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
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
     * Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     */
    public double scaleEasingAt(Double time) throws ApiException {
        return scaleEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     */
    public double scaleEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.scaleEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting vector value.
     */
    public void scaleVec(Double time, Vector2 scale) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().startTime(time).endTime(time).start(scale).end(scale).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     */
    public void scaleVec(Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        scaleVec(Node2dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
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
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     */
    public double scaleVecEasingAt(Double time) throws ApiException {
        return scaleVecEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     */
    public double scaleVecEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.scaleVecEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleX The starting scalar value.
     */
    public void scaleX(Double time, Double scaleX) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(scaleX).end(scaleX).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     */
    public void scaleX(Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startScaleX).end(endScaleX).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleX).end(endScaleX).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleX).end(endScaleX).build());
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleX).end(endScaleX).build());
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
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     */
    public double scaleXEasingAt(Double time) throws ApiException {
        return scaleXEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     */
    public double scaleXEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.scaleXEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleY The starting scalar value.
     */
    public void scaleY(Double time, Double scaleY) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().startTime(time).endTime(time).start(scaleY).end(scaleY).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     */
    public void scaleY(Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startScaleY).end(endScaleY).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleY).end(endScaleY).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleY).end(endScaleY).build());
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(Node2dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleY).end(endScaleY).build());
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
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     */
    public double scaleYEasingAt(Double time) throws ApiException {
        return scaleYEasingAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     */
    public double scaleYEasingAt(Object2dTimeOptions options) throws ApiException {
        return api.scaleYEasingAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void startLoopGroup(Double count, Node2dLoopOptions.Builder options) throws ApiException {
        startLoopGroup(options.count(count).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void startTriggerGroup(Double endTime, Node2dTriggerOptions.Builder options) throws ApiException {
        startTriggerGroup(options.endTime(endTime).build());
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
