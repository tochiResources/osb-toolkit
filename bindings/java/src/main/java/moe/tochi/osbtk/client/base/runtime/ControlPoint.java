package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ControlPointAPI;
import moe.tochi.osbtk.model.ControlPointValueRequest;
import moe.tochi.osbtk.client.ControlPointValueOptions;
import java.util.List;

/**
 * The stateless OsbClient `ControlPoint` base client.
 */
public class ControlPoint {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `ControlPoint` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static ControlPointAPI api() {
        return new ControlPointAPI(configuration());
    }

    /**
     * Return the control point's effective beats per minute.
     *
     * @param controlPoint The control point whose properties are queried.
     *
     * @return The BPM for the control point
     */
    public static double bpm(moe.tochi.osbtk.model.ControlPoint controlPoint) throws ApiException {
        return bpm(ControlPointValueOptions.builder().controlPoint(controlPoint).build());
    }

    /**
     * Return the control point's effective beats per minute.
     *
     * @param options A property query against a control point.
     *
     * @return The BPM for the control point
     */
    public static double bpm(ControlPointValueOptions options) throws ApiException {
        return api().bpm(new ControlPointValueRequest()
            .controlPoint(options.controlPoint)).getValue();
    }

    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @param controlPoint The control point whose properties are queried.
     *
     * @return Whether the control point is inherited
     */
    public static boolean isInherited(moe.tochi.osbtk.model.ControlPoint controlPoint) throws ApiException {
        return isInherited(ControlPointValueOptions.builder().controlPoint(controlPoint).build());
    }

    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @param options A property query against a control point.
     *
     * @return Whether the control point is inherited
     */
    public static boolean isInherited(ControlPointValueOptions options) throws ApiException {
        return api().isInherited(new ControlPointValueRequest()
            .controlPoint(options.controlPoint)).getValue();
    }
}
