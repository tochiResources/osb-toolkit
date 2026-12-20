import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Sprite2dAPI } from '../../../../api/storyboard/Sprite2dAPI';
import { Node2d as Node2dBase } from './Node2d';
import type { DOFSpriteInfo } from '../../../../models/storyboard/DOFSpriteInfo';
import type { ExportSettings } from '../../../../models/io/ExportSettings';
import type { LODSpriteInfo } from '../../../../models/storyboard/LODSpriteInfo';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { Sprite2dInfo } from '../../../../models/storyboard/Sprite2dInfo';
import type { Sprite2dState } from '../../../../models/storyboard/Sprite2dState';
import { BoolResultFromJSON } from '../../../../models/api/core/BoolResult';
import { DOFSpriteInfoFromJSON } from '../../../../models/storyboard/DOFSpriteInfo';
import { LODSpriteInfoFromJSON } from '../../../../models/storyboard/LODSpriteInfo';
import { Object2dAdditiveRequestToJSON } from '../../../../models/api/storyboard/Object2dAdditiveRequest';
import { Object2dRequestToJSON } from '../../../../models/api/storyboard/Object2dRequest';
import { Object2dStateRequestToJSON } from '../../../../models/api/storyboard/Object2dStateRequest';
import { Object2dTimeRequestToJSON } from '../../../../models/api/storyboard/Object2dTimeRequest';
import { Object2dWriteOsbRequestToJSON } from '../../../../models/api/storyboard/Object2dWriteOsbRequest';
import { OkResultFromJSON } from '../../../../models/api/core/OkResult';
import { Sprite2dConfigureRequestToJSON } from '../../../../models/api/storyboard/Sprite2dConfigureRequest';
import { Sprite2dInfoFromJSON } from '../../../../models/storyboard/Sprite2dInfo';
import { Sprite2dStateFromJSON } from '../../../../models/storyboard/Sprite2dState';
import { StringResultFromJSON } from '../../../../models/api/core/StringResult';
import type { Object2dAdditiveOptions, Object2dStateOptions, Object2dTimeOptions, Object2dWriteOsbOptions, Sprite2dConfigureOptions } from '../../../options';
import { isObject2dAdditiveOptions, isObject2dStateOptions, isObject2dTimeOptions, isObject2dWriteOsbOptions } from '../../../options';
import { normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Sprite2d` base client.
 */
export abstract class Sprite2d extends Node2dBase implements Disposable {
    /** Creates a new `Sprite2d` base client. */
    constructor(
        configuration: Configuration,
        value: Object2d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Object2d & Node2d;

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
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param time The command start time in milliseconds.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(time: number): Promise<void>;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(startTime: number, endTime: number): Promise<void>;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param options An additive-blend mutation request for a 2D sprite.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(options: Object2dAdditiveOptions): Promise<void>;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param options An additive-blend mutation request for a 2D sprite.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(...args: unknown[]): Promise<void> {
        const options: Object2dAdditiveOptions =
            args.length === 1 && isObject2dAdditiveOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Object2dAdditiveOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Object2dAdditiveOptions)
            : (() => {
                  throw new TypeError(`additive: unsupported arguments`);
              })();
        await new Sprite2dAPI(this.configuration).additive({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Sprite2dAPI['additive']>[0]), object: this.value } as Parameters<Sprite2dAPI['additive']>[0]);
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * Synchronous variant of `additive`.
     *
     * @param time The command start time in milliseconds.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    additiveSync(time: number): void;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * Synchronous variant of `additive`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    additiveSync(startTime: number, endTime: number): void;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * Synchronous variant of `additive`.
     *
     * @param options An additive-blend mutation request for a 2D sprite.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    additiveSync(options: Object2dAdditiveOptions): void;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * Synchronous variant of `additive`.
     *
     * @param options An additive-blend mutation request for a 2D sprite.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    additiveSync(...args: unknown[]): void {
        const options: Object2dAdditiveOptions =
            args.length === 1 && isObject2dAdditiveOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Object2dAdditiveOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Object2dAdditiveOptions)
            : (() => {
                  throw new TypeError(`additive: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Sprite2d.additive', Object2dAdditiveRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Sprite2dAPI['additive']>[0]), object: this.value } as Parameters<Sprite2dAPI['additive']>[0]), OkResultFromJSON);
    }

    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    async additiveAt(time: number): Promise<boolean>;
    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    async additiveAt(options: Object2dTimeOptions): Promise<boolean>;
    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    async additiveAt(...args: unknown[]): Promise<boolean> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`additiveAt: unsupported arguments`);
              })();
        return (await new Sprite2dAPI(this.configuration).additiveAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['additiveAt']>[0])).value;
    }

    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * Synchronous variant of `additiveAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    additiveAtSync(time: number): boolean;
    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * Synchronous variant of `additiveAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    additiveAtSync(options: Object2dTimeOptions): boolean;
    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * Synchronous variant of `additiveAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    additiveAtSync(...args: unknown[]): boolean {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`additiveAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Sprite2d.additiveAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Sprite2dAPI['additiveAt']>[0]), BoolResultFromJSON)).value;
    }

    /**
     * Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Sprite2dConfigureOptions): Promise<Sprite2dInfo> {
        return new Sprite2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Sprite2dAPI['configure']>[0]);
    }

    /**
     * Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Sprite2dConfigureOptions): Sprite2dInfo {
        return syncBridgeCall(this.configuration, 'Sprite2d.configure', Sprite2dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Sprite2dAPI['configure']>[0]), Sprite2dInfoFromJSON);
    }

    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    async dofAt(time: number): Promise<DOFSpriteInfo>;
    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    async dofAt(options: Object2dTimeOptions): Promise<DOFSpriteInfo>;
    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    async dofAt(...args: unknown[]): Promise<DOFSpriteInfo> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return new Sprite2dAPI(this.configuration).dofAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['dofAt']>[0]);
    }

    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    dofAtSync(time: number): DOFSpriteInfo;
    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    dofAtSync(options: Object2dTimeOptions): DOFSpriteInfo;
    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    dofAtSync(...args: unknown[]): DOFSpriteInfo {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Sprite2d.dofAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Sprite2dAPI['dofAt']>[0]), DOFSpriteInfoFromJSON);
    }

    /**
     * Return the 2d sprite's identity, transform, texture and fallback information.
     *
     * @returns Return the 2d sprite's identity, transform, texture and fallback information.
     */
    async info(): Promise<Sprite2dInfo> {
        return new Sprite2dAPI(this.configuration).info({ object: this.value } as Parameters<Sprite2dAPI['info']>[0]);
    }

    /**
     * Return the 2d sprite's identity, transform, texture and fallback information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 2d sprite's identity, transform, texture and fallback information.
     */
    infoSync(): Sprite2dInfo {
        return syncBridgeCall(this.configuration, 'Sprite2d.info', Object2dRequestToJSON({ object: this.value } as Parameters<Sprite2dAPI['info']>[0]), Sprite2dInfoFromJSON);
    }

    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    async lodAt(time: number): Promise<LODSpriteInfo>;
    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    async lodAt(options: Object2dTimeOptions): Promise<LODSpriteInfo>;
    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    async lodAt(...args: unknown[]): Promise<LODSpriteInfo> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return new Sprite2dAPI(this.configuration).lodAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['lodAt']>[0]);
    }

    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    lodAtSync(time: number): LODSpriteInfo;
    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    lodAtSync(options: Object2dTimeOptions): LODSpriteInfo;
    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    lodAtSync(...args: unknown[]): LODSpriteInfo {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Sprite2d.lodAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Sprite2dAPI['lodAt']>[0]), LODSpriteInfoFromJSON);
    }

    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    async stateAt(time: number): Promise<Sprite2dState>;
    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    async stateAt(options: Object2dStateOptions): Promise<Sprite2dState>;
    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    async stateAt(...args: unknown[]): Promise<Sprite2dState> {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Sprite2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Sprite2dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    stateAtSync(time: number): Sprite2dState;
    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    stateAtSync(options: Object2dStateOptions): Sprite2dState;
    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    stateAtSync(...args: unknown[]): Sprite2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Sprite2d.stateAt', Object2dStateRequestToJSON({ ...options, node: this.value } as Parameters<Sprite2dAPI['stateAt']>[0]), Sprite2dStateFromJSON);
    }

    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    async texturePathAt(time: number): Promise<string>;
    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    async texturePathAt(options: Object2dTimeOptions): Promise<string>;
    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    async texturePathAt(...args: unknown[]): Promise<string> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`texturePathAt: unsupported arguments`);
              })();
        return (await new Sprite2dAPI(this.configuration).texturePathAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['texturePathAt']>[0])).value;
    }

    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * Synchronous variant of `texturePathAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    texturePathAtSync(time: number): string;
    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * Synchronous variant of `texturePathAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    texturePathAtSync(options: Object2dTimeOptions): string;
    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * Synchronous variant of `texturePathAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    texturePathAtSync(...args: unknown[]): string {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`texturePathAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Sprite2d.texturePathAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Sprite2dAPI['texturePathAt']>[0]), StringResultFromJSON)).value;
    }

    /**
     * Write the 2d sprite as .osb text.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    async writeOsb(): Promise<string>;
    /**
     * Write the 2d sprite as .osb text.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    async writeOsb(exportSettings: ExportSettings | null): Promise<string>;
    /**
     * Write the 2d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 2D object.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    async writeOsb(options: Object2dWriteOsbOptions): Promise<string>;
    /**
     * Write the 2d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 2D object.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    async writeOsb(...args: unknown[]): Promise<string> {
        const options: Object2dWriteOsbOptions =
            args.length === 1 && isObject2dWriteOsbOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Object2dWriteOsbOptions)
            : args.length === 1
            ? ({ exportSettings: args[0] } as Object2dWriteOsbOptions)
            : (() => {
                  throw new TypeError(`writeOsb: unsupported arguments`);
              })();
        return (await new Sprite2dAPI(this.configuration).writeOsb({ ...options, object: this.value } as Parameters<Sprite2dAPI['writeOsb']>[0])).value;
    }

    /**
     * Write the 2d sprite as .osb text.
     *
     * Synchronous variant of `writeOsb`.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    writeOsbSync(): string;
    /**
     * Write the 2d sprite as .osb text.
     *
     * Synchronous variant of `writeOsb`.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    writeOsbSync(exportSettings: ExportSettings | null): string;
    /**
     * Write the 2d sprite as .osb text.
     *
     * Synchronous variant of `writeOsb`.
     *
     * @param options A `.osb` write request for a 2D object.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    writeOsbSync(options: Object2dWriteOsbOptions): string;
    /**
     * Write the 2d sprite as .osb text.
     *
     * Synchronous variant of `writeOsb`.
     *
     * @param options A `.osb` write request for a 2D object.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    writeOsbSync(...args: unknown[]): string {
        const options: Object2dWriteOsbOptions =
            args.length === 1 && isObject2dWriteOsbOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Object2dWriteOsbOptions)
            : args.length === 1
            ? ({ exportSettings: args[0] } as Object2dWriteOsbOptions)
            : (() => {
                  throw new TypeError(`writeOsb: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Sprite2d.writeOsb', Object2dWriteOsbRequestToJSON({ ...options, object: this.value } as Parameters<Sprite2dAPI['writeOsb']>[0]), StringResultFromJSON)).value;
    }
}
