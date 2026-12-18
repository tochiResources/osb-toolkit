import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { ControlPointAPI } from '../../../../api/beatmap/ControlPointAPI';
import type { ControlPoint as ControlPointModel } from '../../../../models/beatmap/ControlPoint';
import type { ControlPoint as ControlPointRuntime } from '../../../runtime/beatmap/ControlPoint';
import type { ControlPointConfigureOptions } from '../../../options';
import { isControlPointConfigureOptions } from '../../../options';

/**
 * The abstract osbClient `ControlPoint` base client.
 */
export abstract class ControlPoint implements Disposable {
    /** Creates a new `ControlPoint` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: ControlPointModel
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Return the control point's effective beats per minute.
     *
     * @returns The BPM for the control point
     */
    async bpm(): Promise<number> {
        return (await new ControlPointAPI(this.configuration).bpm({ controlPoint: this.value } as Parameters<ControlPointAPI['bpm']>[0])).value;
    }

    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @returns Whether the control point is inherited
     */
    async isInherited(): Promise<boolean> {
        return (await new ControlPointAPI(this.configuration).isInherited({ controlPoint: this.value } as Parameters<ControlPointAPI['isInherited']>[0])).value;
    }

    /**
     * Update the control point runtime value's fields and return it.
     *
     * @returns Update the control point runtime value's fields and return it.
     */
    async configure(options: ControlPointConfigureOptions): Promise<ControlPointRuntime> {
        const value = await new ControlPointAPI(this.configuration).configure({ ...options, controlPoint: this.value } as Parameters<ControlPointAPI['configure']>[0]);
        return this.createValueClient('ControlPoint', value) as ControlPointRuntime;
    }
}
