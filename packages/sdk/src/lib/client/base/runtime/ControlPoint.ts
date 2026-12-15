import type { Configuration } from '../../../runtime';
import type { ControlPointAPI } from '../../../api/ControlPointAPI';
import type { ControlPointValueOptions } from '../../options';

/**
 * The stateless osbClient `ControlPoint` base client.
 */
export class ControlPoint {
    /** The stateless native bridge configuration resolved by the `ControlPoint` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ControlPoint` must be bound to a stateless native bridge.');
    }

    /** The generated `ControlPoint` API client bound to the stateless native bridge. */
    protected static get api(): ControlPointAPI {
        throw new Error('osbClient `ControlPoint` must be bound to a stateless native bridge.');
    }

    /**
     * Return the control point's effective beats per minute.
     *
     * @returns The BPM for the control point
     */
    static async bpm(options: ControlPointValueOptions): Promise<number> {
        return (await this.api.bpm(options)).value;
    }

    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @returns Whether the control point is inherited
     */
    static async isInherited(options: ControlPointValueOptions): Promise<boolean> {
        return (await this.api.isInherited(options)).value;
    }
}
