import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Sprite3dAPI } from '../../../../api/storyboard/Sprite3dAPI';
import { Node3d as Node3dBase } from './Node3d';
import type { Color4 } from '../../../../models/color/Color4';
import type { DOFSpriteInfo } from '../../../../models/storyboard/DOFSpriteInfo';
import type { EasingValue } from '../../../../models/easing/EasingValue';
import type { ExportSettings } from '../../../../models/optimize/ExportSettings';
import type { LODSpriteInfo } from '../../../../models/storyboard/LODSpriteInfo';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { SorterType } from '../../../../models/storyboard/SorterType';
import type { Sprite3dInfo } from '../../../../models/storyboard/Sprite3dInfo';
import type { Sprite3dState } from '../../../../models/storyboard/Sprite3dState';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Object3dAdditiveOptions, Object3dStateOptions, Object3dTimeOptions, Object3dWriteOsbOptions, Sprite3dConfigureOptions } from '../../../options';
import { isObject3dAdditiveOptions, isObject3dStateOptions, isObject3dTimeOptions, isObject3dWriteOsbOptions, isSprite3dConfigureOptions } from '../../../options';
import type { CommandEasing, CubicBezierEasingInput } from '../../../options';
import { isCommandEasing, normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Sprite3d` base client.
 */
export abstract class Sprite3d extends Node3dBase implements Disposable {
    /** Creates a new `Sprite3d` base client. */
    constructor(
        configuration: Configuration,
        value: Node3d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Node3d & Object3d;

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
     * Apply an additive-blend command to the 3d sprite.
     *
     * @returns Apply an additive-blend command to the 3d sprite.
     */
    async additive(): Promise<void>;
    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     *
     * @returns Apply an additive-blend command to the 3d sprite.
     */
    async additive(easing: CommandEasing): Promise<void>;
    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Apply an additive-blend command to the 3d sprite.
     */
    async additive(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply an additive-blend command to the 3d sprite.
     */
    async additive(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param additive Whether additive blending is enabled.
     *
     * @returns Apply an additive-blend command to the 3d sprite.
     */
    async additive(easing: CommandEasing, startTime: number, endTime: number, additive: boolean | null): Promise<void>;
    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param options An additive-blend mutation request for a 3D sprite.
     *
     * @returns Apply an additive-blend command to the 3d sprite.
     */
    async additive(options: Object3dAdditiveOptions): Promise<void>;
    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param options An additive-blend mutation request for a 3D sprite.
     *
     * @returns Apply an additive-blend command to the 3d sprite.
     */
    async additive(optionsOrEasing?: Object3dAdditiveOptions | CommandEasing, startTime?: number, endTime?: number, additive?: boolean | null): Promise<void> {
        const options: Object3dAdditiveOptions = isObject3dAdditiveOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, additive: additive } as Object3dAdditiveOptions);
        await new Sprite3dAPI(this.configuration).additive({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Sprite3dAPI['additive']>[0]), object: this.value } as Parameters<Sprite3dAPI['additive']>[0]);
    }

    /**
     * Return whether the 3d sprite is additive at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 3d sprite is additive at a time.
     */
    async additiveAt(time: number): Promise<boolean>;
    /**
     * Return whether the 3d sprite is additive at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 3d sprite is additive at a time.
     */
    async additiveAt(options: Object3dTimeOptions): Promise<boolean>;
    /**
     * Return whether the 3d sprite is additive at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 3d sprite is additive at a time.
     */
    async additiveAt(optionsOrTime?: Object3dTimeOptions | number): Promise<boolean> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Sprite3dAPI(this.configuration).additiveAt({ ...options, object: this.value } as Parameters<Sprite3dAPI['additiveAt']>[0])).value;
    }

    /**
     * Configure the 3d sprite's state and flags and return its information.
     *
     * @returns Configure the 3d sprite's state and flags and return its information.
     */
    async configure(options: Sprite3dConfigureOptions): Promise<Sprite3dInfo> {
        return new Sprite3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Sprite3dAPI['configure']>[0]);
    }

    /**
     * Return the 3d sprite's depth-of-field fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d sprite's depth-of-field fallback information at a time.
     */
    async dofAt(time: number): Promise<DOFSpriteInfo>;
    /**
     * Return the 3d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d sprite's depth-of-field fallback information at a time.
     */
    async dofAt(options: Object3dTimeOptions): Promise<DOFSpriteInfo>;
    /**
     * Return the 3d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d sprite's depth-of-field fallback information at a time.
     */
    async dofAt(optionsOrTime?: Object3dTimeOptions | number): Promise<DOFSpriteInfo> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return new Sprite3dAPI(this.configuration).dofAt({ ...options, object: this.value } as Parameters<Sprite3dAPI['dofAt']>[0]);
    }

    /**
     * Return the 3d sprite's identity, transform, texture and fallback information.
     *
     * @returns Return the 3d sprite's identity, transform, texture and fallback information.
     */
    async info(): Promise<Sprite3dInfo> {
        return new Sprite3dAPI(this.configuration).info({ object: this.value } as Parameters<Sprite3dAPI['info']>[0]);
    }

    /**
     * Return the 3d sprite's level-of-detail fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d sprite's level-of-detail fallback information at a time.
     */
    async lodAt(time: number): Promise<LODSpriteInfo>;
    /**
     * Return the 3d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d sprite's level-of-detail fallback information at a time.
     */
    async lodAt(options: Object3dTimeOptions): Promise<LODSpriteInfo>;
    /**
     * Return the 3d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d sprite's level-of-detail fallback information at a time.
     */
    async lodAt(optionsOrTime?: Object3dTimeOptions | number): Promise<LODSpriteInfo> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return new Sprite3dAPI(this.configuration).lodAt({ ...options, object: this.value } as Parameters<Sprite3dAPI['lodAt']>[0]);
    }

    /**
     * Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    async stateAt(time: number): Promise<Sprite3dState>;
    /**
     * Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    async stateAt(options: Object3dStateOptions): Promise<Sprite3dState>;
    /**
     * Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    async stateAt(optionsOrTime?: Object3dStateOptions | number): Promise<Sprite3dState> {
        const options: Object3dStateOptions = isObject3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dStateOptions);
        return new Sprite3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Sprite3dAPI['stateAt']>[0]);
    }

    /**
     * Return the 3d sprite's active texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d sprite's active texture path at a time.
     */
    async texturePathAt(time: number): Promise<string>;
    /**
     * Return the 3d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d sprite's active texture path at a time.
     */
    async texturePathAt(options: Object3dTimeOptions): Promise<string>;
    /**
     * Return the 3d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d sprite's active texture path at a time.
     */
    async texturePathAt(optionsOrTime?: Object3dTimeOptions | number): Promise<string> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Sprite3dAPI(this.configuration).texturePathAt({ ...options, object: this.value } as Parameters<Sprite3dAPI['texturePathAt']>[0])).value;
    }

    /**
     * Write the 3d sprite as .osb text.
     *
     * @returns Write the 3d sprite as .osb text.
     */
    async writeOsb(): Promise<string>;
    /**
     * Write the 3d sprite as .osb text.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns Write the 3d sprite as .osb text.
     */
    async writeOsb(exportSettings: ExportSettings | null): Promise<string>;
    /**
     * Write the 3d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 3D object.
     *
     * @returns Write the 3d sprite as .osb text.
     */
    async writeOsb(options: Object3dWriteOsbOptions): Promise<string>;
    /**
     * Write the 3d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 3D object.
     *
     * @returns Write the 3d sprite as .osb text.
     */
    async writeOsb(optionsOrExportSettings?: Object3dWriteOsbOptions | ExportSettings | null): Promise<string> {
        const options: Object3dWriteOsbOptions = isObject3dWriteOsbOptions(optionsOrExportSettings)
            ? optionsOrExportSettings
            : ({ exportSettings: optionsOrExportSettings } as Object3dWriteOsbOptions);
        return (await new Sprite3dAPI(this.configuration).writeOsb({ ...options, object: this.value } as Parameters<Sprite3dAPI['writeOsb']>[0])).value;
    }
}
