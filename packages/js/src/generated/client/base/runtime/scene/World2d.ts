import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { World2dAPI } from '../../../../api/scene/World2dAPI';
import { World as WorldBase } from './World';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { World } from '../../../../models/scene/World';
import { WorldFromJSON } from '../../../../models/scene/World';
import { WorldCreateRequestToJSON } from '../../../../models/api/scene/WorldCreateRequest';
import type { World2d as World2dRuntime } from '../../../runtime/scene/World2d';
import type { WorldCreateOptions } from '../../../options';
import { isWorldCreateOptions } from '../../../options';

/**
 * The abstract osbClient `World2d` base client.
 */
export abstract class World2d extends WorldBase implements Disposable {
    /** Creates a new `World2d` base client. */
    constructor(
        configuration: Configuration,
        value: World
    ) {
        super(configuration, value as never);
    }

    declare readonly value: World;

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
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(): Promise<World2dRuntime>;
    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(children: Node3d[]): Promise<World2dRuntime>;
    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(children: Node3d[], options?: Omit<WorldCreateOptions, 'children'>): Promise<World2dRuntime>;
    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(options: WorldCreateOptions): Promise<World2dRuntime>;
    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(...args: unknown[]): Promise<World2dRuntime> {
        const options: WorldCreateOptions =
            args.length === 1 && isWorldCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldCreateOptions)
            : args.length === 1
            ? ({ children: args[0] } as WorldCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), children: args[0] } as WorldCreateOptions)
            : (() => {
                  throw new TypeError(`create: unsupported arguments`);
              })();
        const value = await new World2dAPI(this.configuration).create(options);
        return this.createValueClient('World2d', value) as World2dRuntime;
    }

    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(): World2dRuntime;
    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(children: Node3d[]): World2dRuntime;
    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(children: Node3d[], options?: Omit<WorldCreateOptions, 'children'>): World2dRuntime;
    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(options: WorldCreateOptions): World2dRuntime;
    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(...args: unknown[]): World2dRuntime {
        const options: WorldCreateOptions =
            args.length === 1 && isWorldCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldCreateOptions)
            : args.length === 1
            ? ({ children: args[0] } as WorldCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), children: args[0] } as WorldCreateOptions)
            : (() => {
                  throw new TypeError(`create: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'World2d.create', WorldCreateRequestToJSON(options), WorldFromJSON);
        return this.createValueClient('World2d', value) as World2dRuntime;
    }
}
