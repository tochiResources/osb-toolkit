import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { ControlPointAPI } from '../../../api/ControlPointAPI';
import type { ControlPointValueOptions } from '../../options';

/**
 * The abstract osbClient `ControlPoint` base client.
 */
export abstract class ControlPoint implements Disposable {
    /** Creates a new `ControlPoint` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: ControlPointAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Return the control point's effective beats per minute.
     *
     * @returns The BPM for the control point
     */
    async bpm(options: ControlPointValueOptions): Promise<number> {
        return (await this.api.bpm(options)).value;
    }

    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @returns Whether the control point is inherited
     */
    async isInherited(options: ControlPointValueOptions): Promise<boolean> {
        return (await this.api.isInherited(options)).value;
    }
}
