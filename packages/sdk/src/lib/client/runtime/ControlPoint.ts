import { ControlPointAPI } from '../../api/ControlPointAPI';
import type { ControlPointValueOptions } from '../options';
import { isControlPointValueOptions } from '../options';

/**
 * The clean `ControlPoint` client.
 */
export class ControlPoint {
    constructor(private readonly api: ControlPointAPI) {}

    static instanceOf(value: unknown): value is ControlPoint {
        return value instanceof ControlPoint;
    }

    /**
     * A `ControlPoint.*` value query.
     *
     * @returns The BPM for the control point
     */
    async bpm(options: ControlPointValueOptions): Promise<number> {
        return (await this.api.bpm(options)).value;
    }

    /**
     * A `ControlPoint.*` value query.
     *
     * @returns Whether the control point is inherited
     */
    async isInherited(options: ControlPointValueOptions): Promise<boolean> {
        return (await this.api.isInherited(options)).value;
    }
}
