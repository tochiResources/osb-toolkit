import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Sprite3dAPI } from '../../../../api/storyboard/Sprite3dAPI';
import { Node3d as Node3dBase } from './Node3d';
import type { DOFSpriteInfo } from '../../../../models/storyboard/DOFSpriteInfo';
import type { EasingValue } from '../../../../models/easing/EasingValue';
import type { ExportSettings } from '../../../../models/io/ExportSettings';
import type { LODSpriteInfo } from '../../../../models/storyboard/LODSpriteInfo';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { SorterType } from '../../../../models/storyboard/SorterType';
import type { Sprite3dInfo } from '../../../../models/storyboard/Sprite3dInfo';
import type { Sprite3dState } from '../../../../models/storyboard/Sprite3dState';
import type { Vector3 } from '../../../../models/core/Vector3';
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
    async additive(...args: unknown[]): Promise<void> {
        const options: Object3dAdditiveOptions =
            args.length === 1 && isObject3dAdditiveOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Object3dAdditiveOptions)
            : args.length === 1
            ? ({ easing: args[0] } as Object3dAdditiveOptions)
            : args.length === 2
            ? ({ easing: args[0], startTime: args[1] } as Object3dAdditiveOptions)
            : args.length === 3
            ? ({ easing: args[0], startTime: args[1], endTime: args[2] } as Object3dAdditiveOptions)
            : args.length === 4
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], additive: args[3] } as Object3dAdditiveOptions)
            : (() => {
                  throw new TypeError(`additive: unsupported arguments`);
              })();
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
    async additiveAt(...args: unknown[]): Promise<boolean> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`additiveAt: unsupported arguments`);
              })();
        return (await new Sprite3dAPI(this.configuration).additiveAt({ ...options, object: this.value } as Parameters<Sprite3dAPI['additiveAt']>[0])).value;
    }

    /**
     * Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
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
    async dofAt(...args: unknown[]): Promise<DOFSpriteInfo> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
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
    async lodAt(...args: unknown[]): Promise<LODSpriteInfo> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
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
    async stateAt(...args: unknown[]): Promise<Sprite3dState> {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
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
    async texturePathAt(...args: unknown[]): Promise<string> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`texturePathAt: unsupported arguments`);
              })();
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
    async writeOsb(...args: unknown[]): Promise<string> {
        const options: Object3dWriteOsbOptions =
            args.length === 1 && isObject3dWriteOsbOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Object3dWriteOsbOptions)
            : args.length === 1
            ? ({ exportSettings: args[0] } as Object3dWriteOsbOptions)
            : (() => {
                  throw new TypeError(`writeOsb: unsupported arguments`);
              })();
        return (await new Sprite3dAPI(this.configuration).writeOsb({ ...options, object: this.value } as Parameters<Sprite3dAPI['writeOsb']>[0])).value;
    }
}
