import { ControlPointAPI } from '../../api/ControlPointAPI';
import type { ControlPointValueOptions } from '../options';

/**
 * The osbClient `ControlPoint` client.
 */
export class ControlPoint {
    /**
     * Creates a new `ControlPoint` client.
     */
    constructor(private readonly api: ControlPointAPI) {}

    /**
     * Returns whether `value` is a `ControlPoint` instance.
     */
    static instanceOf(value: unknown): value is ControlPoint {
        return value instanceof ControlPoint;
    }

    /**
     * The BPM for the control point
     *
     * @returns The BPM for the control point
     */
    async bpm(options: ControlPointValueOptions): Promise<number> {
        return (await this.api.bpm(options)).value;
    }

    /**
     * Whether the control point is inherited
     *
     * @returns Whether the control point is inherited
     */
    async isInherited(options: ControlPointValueOptions): Promise<boolean> {
        return (await this.api.isInherited(options)).value;
    }
}
