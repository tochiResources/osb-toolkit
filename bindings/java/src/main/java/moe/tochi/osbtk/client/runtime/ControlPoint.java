package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.ControlPointAPI;
import moe.tochi.osbtk.model.ControlPoint;
import moe.tochi.osbtk.model.ControlPointValueRequest;
import moe.tochi.osbtk.client.ControlPointValueOptions;
import java.util.List;

/**
 * The clean `ControlPoint` client.
 */
public final class ControlPoint {
    private final ControlPointAPI api;

    public ControlPoint(ControlPointAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof ControlPoint;
    }

    /**
     * A `ControlPoint.*` value query.
     *
     * @param controlPoint The control point value.
     *
     * @return The BPM for the control point
     */
    public double bpm(ControlPoint controlPoint) throws ApiException {
        return bpm(ControlPointValueOptions.builder().controlPoint(controlPoint).build());
    }

    /**
     * A `ControlPoint.*` value query.
     *
     * @param options A `ControlPoint.*` value query.
     *
     * @return The BPM for the control point
     */
    public double bpm(ControlPointValueOptions options) throws ApiException {
        return api.bpm(new ControlPointValueRequest()
            .controlPoint(options.controlPoint)).getValue();
    }

    /**
     * A `ControlPoint.*` value query.
     *
     * @param controlPoint The control point value.
     *
     * @return Whether the control point is inherited
     */
    public boolean isInherited(ControlPoint controlPoint) throws ApiException {
        return isInherited(ControlPointValueOptions.builder().controlPoint(controlPoint).build());
    }

    /**
     * A `ControlPoint.*` value query.
     *
     * @param options A `ControlPoint.*` value query.
     *
     * @return Whether the control point is inherited
     */
    public boolean isInherited(ControlPointValueOptions options) throws ApiException {
        return api.isInherited(new ControlPointValueRequest()
            .controlPoint(options.controlPoint)).getValue();
    }
}
