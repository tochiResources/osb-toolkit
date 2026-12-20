import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { ControlPointAPI } from '../../../../api/beatmap/ControlPointAPI';
import type { ControlPoint as ControlPointModel } from '../../../../models/beatmap/ControlPoint';
import { BoolResultFromJSON } from '../../../../models/api/core/BoolResult';
import { ControlPointFromJSON } from '../../../../models/beatmap/ControlPoint';
import { ControlPointConfigureRequestToJSON } from '../../../../models/api/beatmap/ControlPointConfigureRequest';
import { ControlPointValueRequestToJSON } from '../../../../models/api/beatmap/ControlPointValueRequest';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import type { ControlPoint as ControlPointRuntime } from '../../../runtime/beatmap/ControlPoint';
import type { ControlPointConfigureOptions } from '../../../options';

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
    protected createValueClient(tag: string, _value: unknown): unknown {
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
     * Return the control point's effective beats per minute.
     *
     * Synchronous variant of `bpm`.
     *
     * @returns The BPM for the control point
     */
    bpmSync(): number {
        return (syncBridgeCall(this.configuration, 'ControlPoint.bpm', ControlPointValueRequestToJSON({ controlPoint: this.value } as Parameters<ControlPointAPI['bpm']>[0]), ScalarResultFromJSON)).value;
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
     * Return whether the control point is inherited rather than a red timing point.
     *
     * Synchronous variant of `isInherited`.
     *
     * @returns Whether the control point is inherited
     */
    isInheritedSync(): boolean {
        return (syncBridgeCall(this.configuration, 'ControlPoint.isInherited', ControlPointValueRequestToJSON({ controlPoint: this.value } as Parameters<ControlPointAPI['isInherited']>[0]), BoolResultFromJSON)).value;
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

    /**
     * Update the control point runtime value's fields and return it.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Update the control point runtime value's fields and return it.
     */
    configureSync(options: ControlPointConfigureOptions): ControlPointRuntime {
        const value = syncBridgeCall(this.configuration, 'ControlPoint.configure', ControlPointConfigureRequestToJSON({ ...options, controlPoint: this.value } as Parameters<ControlPointAPI['configure']>[0]), ControlPointFromJSON);
        return this.createValueClient('ControlPoint', value) as ControlPointRuntime;
    }
}
