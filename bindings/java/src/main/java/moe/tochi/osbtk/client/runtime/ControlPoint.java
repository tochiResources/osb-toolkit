package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.ControlPointAPI;
import moe.tochi.osbtk.model.ControlPointValueRequest;
import moe.tochi.osbtk.client.ControlPointValueOptions;
import java.util.List;

/**
 * The OsbClient `ControlPoint` client.
 */
public final class ControlPoint {
    private final ControlPointAPI api;

    /**
     * Creates a ControlPoint OsbClient.
     *
     * @param api the ControlPoint API
     */
    public ControlPoint(ControlPointAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `ControlPoint` client.
     *
     * @param value the value to test
     * @return true when the value is a `ControlPoint` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof ControlPoint;
    }

    /**
     * Return the control point's effective beats per minute.
     *
     * @param options A property query against a control point.
     *
     * @return The BPM for the control point
     */
    public double bpm(ControlPointValueOptions options) throws ApiException {
        return api.bpm(new ControlPointValueRequest()
            .controlPoint(options.controlPoint)).getValue();
    }

    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @param options A property query against a control point.
     *
     * @return Whether the control point is inherited
     */
    public boolean isInherited(ControlPointValueOptions options) throws ApiException {
        return api.isInherited(new ControlPointValueRequest()
            .controlPoint(options.controlPoint)).getValue();
    }
}
