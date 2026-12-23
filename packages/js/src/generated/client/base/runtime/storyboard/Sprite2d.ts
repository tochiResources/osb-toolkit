import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Sprite2dAPI } from '../../../../api/storyboard/Sprite2dAPI';
import { Node2d as Node2dBase } from './Node2d';
import type { DOFSpriteInfo } from '../../../../models/storyboard/DOFSpriteInfo';
import type { ExportSettings } from '../../../../models/io/ExportSettings';
import type { LODSpriteInfo } from '../../../../models/storyboard/LODSpriteInfo';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { Sprite2dInfo } from '../../../../models/storyboard/Sprite2dInfo';
import type { Sprite2dState } from '../../../../models/storyboard/Sprite2dState';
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
    additive(time: number): void;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    additive(startTime: number, endTime: number): void;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param options An additive-blend mutation request for a 2D sprite.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    additive(options: Object2dAdditiveOptions): void;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param options An additive-blend mutation request for a 2D sprite.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    additive(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Sprite2dAPI(this.configuration).additive({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Sprite2dAPI['additive']>[0]), object: this.value } as Parameters<Sprite2dAPI['additive']>[0]));
    }

    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    additiveAt(time: number): boolean;
    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    additiveAt(options: Object2dTimeOptions): boolean;
    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    additiveAt(...args: unknown[]): boolean {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`additiveAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Sprite2dAPI(this.configuration).additiveAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['additiveAt']>[0])).value;
    }

    /**
     * Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Sprite2dConfigureOptions): Sprite2dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Sprite2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Sprite2dAPI['configure']>[0]));
    }

    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    dofAt(time: number): DOFSpriteInfo;
    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    dofAt(options: Object2dTimeOptions): DOFSpriteInfo;
    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    dofAt(...args: unknown[]): DOFSpriteInfo {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Sprite2dAPI(this.configuration).dofAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['dofAt']>[0]));
    }

    /**
     * Return the 2d sprite's identity, transform, texture and fallback information.
     *
     * @returns Return the 2d sprite's identity, transform, texture and fallback information.
     */
    info(): Sprite2dInfo {
        return new Sprite2dAPI(this.configuration).info({ object: this.value } as Parameters<Sprite2dAPI['info']>[0]);
    }

    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    lodAt(time: number): LODSpriteInfo;
    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    lodAt(options: Object2dTimeOptions): LODSpriteInfo;
    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    lodAt(...args: unknown[]): LODSpriteInfo {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Sprite2dAPI(this.configuration).lodAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['lodAt']>[0]));
    }

    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    stateAt(time: number): Sprite2dState;
    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    stateAt(options: Object2dStateOptions): Sprite2dState;
    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    stateAt(...args: unknown[]): Sprite2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Sprite2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Sprite2dAPI['stateAt']>[0]));
    }

    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    texturePathAt(time: number): string;
    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    texturePathAt(options: Object2dTimeOptions): string;
    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    texturePathAt(...args: unknown[]): string {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`texturePathAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Sprite2dAPI(this.configuration).texturePathAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['texturePathAt']>[0])).value;
    }

    /**
     * Write the 2d sprite as .osb text.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    writeOsb(): string;
    /**
     * Write the 2d sprite as .osb text.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    writeOsb(exportSettings: ExportSettings | null): string;
    /**
     * Write the 2d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 2D object.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    writeOsb(options: Object2dWriteOsbOptions): string;
    /**
     * Write the 2d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 2D object.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    writeOsb(...args: unknown[]): string {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Sprite2dAPI(this.configuration).writeOsb({ ...options, object: this.value } as Parameters<Sprite2dAPI['writeOsb']>[0])).value;
    }
}
