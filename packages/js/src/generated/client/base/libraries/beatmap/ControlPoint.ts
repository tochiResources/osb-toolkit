import type { Configuration } from '../../../../runtime';
import { ControlPointAPI } from '../../../../api/beatmap/ControlPointAPI';
import type { ControlPoint as ControlPointModel } from '../../../../models/beatmap/ControlPoint';
import type { ControlPointValueOptions } from '../../../options';
import { isControlPointValueOptions } from '../../../options';

/**
 * The stateless osbClient `ControlPoint` base client.
 */
export abstract class ControlPoint {
    /** The stateless native bridge configuration resolved by the `ControlPoint` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ControlPoint` must be bound to a stateless native bridge.');
    }

    /** The generated `ControlPoint` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `ControlPoint` must be bound to a stateless native bridge.');
    }

    /**
     * Return the control point's effective beats per minute.
     *
     * @param controlPoint The control point whose properties are queried.
     *
     * @returns The BPM for the control point
     */
    static async bpm(controlPoint: ControlPointModel): Promise<number>;
    /**
     * Return the control point's effective beats per minute.
     *
     * @param options A property query against a control point.
     *
     * @returns The BPM for the control point
     */
    static async bpm(options: ControlPointValueOptions): Promise<number>;
    /**
     * Return the control point's effective beats per minute.
     *
     * @param options A property query against a control point.
     *
     * @returns The BPM for the control point
     */
    static async bpm(optionsOrControlPoint?: ControlPointValueOptions | ControlPointModel): Promise<number> {
        const options: ControlPointValueOptions = isControlPointValueOptions(optionsOrControlPoint)
            ? optionsOrControlPoint
            : ({ controlPoint: optionsOrControlPoint } as ControlPointValueOptions);
        return (await new ControlPointAPI(this.configuration).bpm(options)).value;
    }

    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @param controlPoint The control point whose properties are queried.
     *
     * @returns Whether the control point is inherited
     */
    static async isInherited(controlPoint: ControlPointModel): Promise<boolean>;
    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @param options A property query against a control point.
     *
     * @returns Whether the control point is inherited
     */
    static async isInherited(options: ControlPointValueOptions): Promise<boolean>;
    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @param options A property query against a control point.
     *
     * @returns Whether the control point is inherited
     */
    static async isInherited(optionsOrControlPoint?: ControlPointValueOptions | ControlPointModel): Promise<boolean> {
        const options: ControlPointValueOptions = isControlPointValueOptions(optionsOrControlPoint)
            ? optionsOrControlPoint
            : ({ controlPoint: optionsOrControlPoint } as ControlPointValueOptions);
        return (await new ControlPointAPI(this.configuration).isInherited(options)).value;
    }
}
