import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { World3dAPI } from '../../../../api/scene/World3dAPI';
import { World as WorldBase } from './World';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { World } from '../../../../models/scene/World';
import { WorldFromJSON } from '../../../../models/scene/World';
import { WorldCreateRequestToJSON } from '../../../../models/api/scene/WorldCreateRequest';
import type { World3d as World3dRuntime } from '../../../runtime/scene/World3d';
import type { WorldCreateOptions } from '../../../options';
import { isWorldCreateOptions } from '../../../options';

/**
 * The abstract osbClient `World3d` base client.
 */
export abstract class World3d extends WorldBase implements Disposable {
    /** Creates a new `World3d` base client. */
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
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(): Promise<World3dRuntime>;
    /**
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(children: Node3d[]): Promise<World3dRuntime>;
    /**
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(children: Node3d[], options?: Omit<WorldCreateOptions, 'children'>): Promise<World3dRuntime>;
    /**
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(options: WorldCreateOptions): Promise<World3dRuntime>;
    /**
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    async create(...args: unknown[]): Promise<World3dRuntime> {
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
        const value = await new World3dAPI(this.configuration).create(options);
        return this.createValueClient('World3d', value) as World3dRuntime;
    }

    /**
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(): World3dRuntime;
    /**
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(children: Node3d[]): World3dRuntime;
    /**
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options The remaining options (`color`, `name`, `opacity`, `orientation`, `pivot`, `position`, `rotation`, `rotationX`, `rotationY`, `rotationZ`, `scale`, `space`, `timeline`, `zDepth`).
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(children: Node3d[], options?: Omit<WorldCreateOptions, 'children'>): World3dRuntime;
    /**
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(options: WorldCreateOptions): World3dRuntime;
    /**
     * Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * Synchronous variant of `create`.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    createSync(...args: unknown[]): World3dRuntime {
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
        const value = syncBridgeCall(this.configuration, 'World3d.create', WorldCreateRequestToJSON(options), WorldFromJSON);
        return this.createValueClient('World3d', value) as World3dRuntime;
    }
}
