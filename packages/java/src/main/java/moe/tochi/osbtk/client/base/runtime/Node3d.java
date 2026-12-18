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
import moe.tochi.osbtk.model.Node3dToggleCommandRequest;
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
import moe.tochi.osbtk.client.Node3dToggleCommandOptions;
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
     * Toggle additive blending on to the 3d node.
     *
     * @param time The time the toggle starts in milliseconds.
     */
    public void additive(Double time) throws ApiException {
        additive(Node3dToggleCommandOptions.builder().startTime(time).endTime(time).build());
    }

    /**
     * Toggle additive blending on to the 3d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     */
    public void additive(Double startTime, Double endTime) throws ApiException {
        additive(Node3dToggleCommandOptions.builder().startTime(startTime).endTime(endTime).build());
    }

    /**
     * Toggle additive blending on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     */
    public void additive(Node3dToggleCommandOptions options) throws ApiException {
        api.additive(new Node3dToggleCommandRequest()
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchor The starting vector value.
     */
    public void anchor(Double time, Vector3 anchor) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().startTime(time).endTime(time).start(anchor).end(anchor).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     */
    public void anchor(Double startTime, Double endTime, Vector3 startAnchor, Vector3 endAnchor) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector3 startAnchor, Vector3 endAnchor) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector3 startAnchor, Vector3 endAnchor) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     */
    public void anchor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector3 startAnchor, Vector3 endAnchor) throws ApiException {
        anchor(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param anchorX The starting scalar value.
     */
    public void anchorX(Double time, Double anchorX) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(anchorX).end(anchorX).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     */
    public void anchorX(Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startAnchorX).end(endAnchorX).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorX).end(endAnchorX).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorX).end(endAnchorX).build());
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     */
    public void anchorX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorX).end(endAnchorX).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param anchorY The starting scalar value.
     */
    public void anchorY(Double time, Double anchorY) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(anchorY).end(anchorY).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     */
    public void anchorY(Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startAnchorY).end(endAnchorY).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorY).end(endAnchorY).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorY).end(endAnchorY).build());
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     */
    public void anchorY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorY).end(endAnchorY).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param anchorZ The starting scalar value.
     */
    public void anchorZ(Double time, Double anchorZ) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(anchorZ).end(anchorZ).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorZ The starting scalar value.
     * @param endAnchorZ The ending scalar value.
     */
    public void anchorZ(Double startTime, Double endTime, Double startAnchorZ, Double endAnchorZ) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startAnchorZ).end(endAnchorZ).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorZ The starting scalar value.
     * @param endAnchorZ The ending scalar value.
     */
    public void anchorZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startAnchorZ, Double endAnchorZ) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorZ).end(endAnchorZ).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorZ The starting scalar value.
     * @param endAnchorZ The ending scalar value.
     */
    public void anchorZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startAnchorZ, Double endAnchorZ) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorZ).end(endAnchorZ).build());
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorZ The starting scalar value.
     * @param endAnchorZ The ending scalar value.
     */
    public void anchorZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startAnchorZ, Double endAnchorZ) throws ApiException {
        anchorZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchorZ).end(endAnchorZ).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Remove all commands from the 3d node.
     */
    public boolean clearAllCommands(Boolean cleanCut, Node3dClearOptions.Builder options) throws ApiException {
        return clearAllCommands(options.cleanCut(cleanCut).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Clear matching commands from the 3d node.
     */
    public boolean clearCommands(Boolean cleanCut, Node3dClearOptions.Builder options) throws ApiException {
        return clearCommands(options.cleanCut(cleanCut).build());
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
     * Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 3D node's static configuration (the shared object configuration plus origin, pivot, depth and sorting).
     *
     * @return Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Node3dInfo configure(Node3dConfigureOptions options) throws ApiException {
        return api.configure(new Node3dConfigureRequest()
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .exclude(options.exclude)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .origin(options.origin)
            .pivot(options.pivot)
            .sortIndex(options.sortIndex)
            .sorter(options.sorter)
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
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param time The time the toggle starts in milliseconds.
     */
    public void flipH(Double time) throws ApiException {
        flipH(Node3dToggleCommandOptions.builder().startTime(time).endTime(time).build());
    }

    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     */
    public void flipH(Double startTime, Double endTime) throws ApiException {
        flipH(Node3dToggleCommandOptions.builder().startTime(startTime).endTime(endTime).build());
    }

    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     */
    public void flipH(Node3dToggleCommandOptions options) throws ApiException {
        api.flipH(new Node3dToggleCommandRequest()
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param time The time the toggle starts in milliseconds.
     */
    public void flipV(Double time) throws ApiException {
        flipV(Node3dToggleCommandOptions.builder().startTime(time).endTime(time).build());
    }

    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     */
    public void flipV(Double startTime, Double endTime) throws ApiException {
        flipV(Node3dToggleCommandOptions.builder().startTime(startTime).endTime(endTime).build());
    }

    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     */
    public void flipV(Node3dToggleCommandOptions options) throws ApiException {
        api.flipV(new Node3dToggleCommandRequest()
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     *
     * @return Check whether the 3d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Double time, Vector3 size) throws ApiException {
        return inScreenBounds(Node3dBoundsOptions.builder().time(time).size(size).build());
    }

    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Check whether the 3d node's sampled bounds intersect the screen.
     */
    public boolean inScreenBounds(Double time, Vector3 size, Node3dBoundsOptions.Builder options) throws ApiException {
        return inScreenBounds(options.time(time).size(size).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param position The starting vector value.
     */
    public void move(Double time, Vector3 position) throws ApiException {
        move(Node3dVectorCommandOptions.builder().startTime(time).endTime(time).start(position).end(position).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     */
    public void move(Double startTime, Double endTime, Vector3 startPosition, Vector3 endPosition) throws ApiException {
        move(Node3dVectorCommandOptions.builder().startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector3 startPosition, Vector3 endPosition) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector3 startPosition, Vector3 endPosition) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     */
    public void move(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector3 startPosition, Vector3 endPosition) throws ApiException {
        move(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param x The starting scalar value.
     */
    public void moveX(Double time, Double x) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(x).end(x).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     */
    public void moveX(Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     */
    public void moveX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startX).end(endX).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param y The starting scalar value.
     */
    public void moveY(Double time, Double y) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(y).end(y).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     */
    public void moveY(Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     */
    public void moveY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startY).end(endY).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param z The starting scalar value.
     */
    public void moveZ(Double time, Double z) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(z).end(z).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startZ The starting scalar value.
     * @param endZ The ending scalar value.
     */
    public void moveZ(Double startTime, Double endTime, Double startZ, Double endZ) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startZ).end(endZ).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startZ The starting scalar value.
     * @param endZ The ending scalar value.
     */
    public void moveZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startZ, Double endZ) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startZ).end(endZ).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startZ The starting scalar value.
     * @param endZ The ending scalar value.
     */
    public void moveZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startZ, Double endZ) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startZ).end(endZ).build());
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startZ The starting scalar value.
     * @param endZ The ending scalar value.
     */
    public void moveZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startZ, Double endZ) throws ApiException {
        moveZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startZ).end(endZ).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(Double time, ParameterType parameter) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().startTime(time).endTime(time).parameter(parameter).build());
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     */
    public void parameter(Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        parameter(Node3dParameterCommandOptions.builder().startTime(startTime).endTime(endTime).parameter(parameter).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param rotation The starting scalar value.
     */
    public void rotate(Double time, Double rotation) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(rotation).end(rotation).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     */
    public void rotate(Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     */
    public void rotate(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param rotationX The starting scalar value.
     */
    public void rotateX(Double time, Double rotationX) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(rotationX).end(rotationX).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     */
    public void rotateX(Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startRotationX).end(endRotationX).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationX).end(endRotationX).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationX).end(endRotationX).build());
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     */
    public void rotateX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationX).end(endRotationX).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param rotationY The starting scalar value.
     */
    public void rotateY(Double time, Double rotationY) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(rotationY).end(rotationY).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     */
    public void rotateY(Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startRotationY).end(endRotationY).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationY).end(endRotationY).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationY).end(endRotationY).build());
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     */
    public void rotateY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationY).end(endRotationY).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param rotationZ The starting scalar value.
     */
    public void rotateZ(Double time, Double rotationZ) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(rotationZ).end(rotationZ).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationZ The starting scalar value.
     * @param endRotationZ The ending scalar value.
     */
    public void rotateZ(Double startTime, Double endTime, Double startRotationZ, Double endRotationZ) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startRotationZ).end(endRotationZ).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationZ The starting scalar value.
     * @param endRotationZ The ending scalar value.
     */
    public void rotateZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startRotationZ, Double endRotationZ) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationZ).end(endRotationZ).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationZ The starting scalar value.
     * @param endRotationZ The ending scalar value.
     */
    public void rotateZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startRotationZ, Double endRotationZ) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationZ).end(endRotationZ).build());
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationZ The starting scalar value.
     * @param endRotationZ The ending scalar value.
     */
    public void rotateZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startRotationZ, Double endRotationZ) throws ApiException {
        rotateZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotationZ).end(endRotationZ).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting scalar value.
     */
    public void scale(Double time, Double scale) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(scale).end(scale).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     */
    public void scale(Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     */
    public void scale(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting vector value.
     */
    public void scaleVec(Double time, Vector3 scale) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().startTime(time).endTime(time).start(scale).end(scale).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     */
    public void scaleVec(Double startTime, Double endTime, Vector3 startScale, Vector3 endScale) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector3 startScale, Vector3 endScale) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector3 startScale, Vector3 endScale) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     */
    public void scaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector3 startScale, Vector3 endScale) throws ApiException {
        scaleVec(Node3dVectorCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param scaleX The starting scalar value.
     */
    public void scaleX(Double time, Double scaleX) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(scaleX).end(scaleX).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     */
    public void scaleX(Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startScaleX).end(endScaleX).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleX).end(endScaleX).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleX).end(endScaleX).build());
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     */
    public void scaleX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleX).end(endScaleX).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param scaleY The starting scalar value.
     */
    public void scaleY(Double time, Double scaleY) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(scaleY).end(scaleY).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     */
    public void scaleY(Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startScaleY).end(endScaleY).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleY).end(endScaleY).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleY).end(endScaleY).build());
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     */
    public void scaleY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleY).end(endScaleY).build());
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
     *
     * @param time The command start time in milliseconds.
     * @param scaleZ The starting scalar value.
     */
    public void scaleZ(Double time, Double scaleZ) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().startTime(time).endTime(time).start(scaleZ).end(scaleZ).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleZ The starting scalar value.
     * @param endScaleZ The ending scalar value.
     */
    public void scaleZ(Double startTime, Double endTime, Double startScaleZ, Double endScaleZ) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().startTime(startTime).endTime(endTime).start(startScaleZ).end(endScaleZ).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleZ The starting scalar value.
     * @param endScaleZ The ending scalar value.
     */
    public void scaleZ(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startScaleZ, Double endScaleZ) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleZ).end(endScaleZ).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleZ The starting scalar value.
     * @param endScaleZ The ending scalar value.
     */
    public void scaleZ(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startScaleZ, Double endScaleZ) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleZ).end(endScaleZ).build());
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleZ The starting scalar value.
     * @param endScaleZ The ending scalar value.
     */
    public void scaleZ(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startScaleZ, Double endScaleZ) throws ApiException {
        scaleZ(Node3dScalarCommandOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScaleZ).end(endScaleZ).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void startLoopGroup(Double count, Node3dLoopOptions.Builder options) throws ApiException {
        startLoopGroup(options.count(count).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public void startTriggerGroup(Double endTime, Node3dTriggerOptions.Builder options) throws ApiException {
        startTriggerGroup(options.endTime(endTime).build());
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
