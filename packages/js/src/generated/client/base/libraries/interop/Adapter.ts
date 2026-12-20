import type { Configuration } from '../../../../runtime';
import { AdapterAPI } from '../../../../api/interop/AdapterAPI';
import type { AdapterDescriptor } from '../../../../models/interop/AdapterDescriptor';
import type { AdapterList } from '../../../../models/interop/AdapterList';
import type { AdapterIdOptions, AdapterRegisterOptions } from '../../../options';
import { isAdapterIdOptions, isAdapterRegisterOptions } from '../../../options';

/**
 * The stateless osbClient `Adapter` base client.
 */
export abstract class Adapter {
    /** The stateless native bridge configuration resolved by the `Adapter` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Adapter` must be bound to a stateless native bridge.');
    }

    /** The generated `Adapter` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Adapter` must be bound to a stateless native bridge.');
    }

    /**
     * Get an adapter by id.
     *
     * @param id The adapter id.
     *
     * @returns The adapter
     */
    static async get(id: string): Promise<AdapterDescriptor>;
    /**
     * Get an adapter by id.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @returns The adapter
     */
    static async get(options: AdapterIdOptions): Promise<AdapterDescriptor>;
    /**
     * Get an adapter by id.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @returns The adapter
     */
    static async get(...args: unknown[]): Promise<AdapterDescriptor> {
        const options: AdapterIdOptions =
            args.length === 1 && isAdapterIdOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ id: args[0] } as AdapterIdOptions)
            : (() => {
                  throw new TypeError(`get: unsupported arguments`);
              })();
        return new AdapterAPI(this.configuration).get(options);
    }

    /**
     * List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.
     *
     * @returns The adapters
     */
    static async list(): Promise<AdapterList> {
        return new AdapterAPI(this.configuration).list();
    }

    /**
     * Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
     *
     * @param adapter The adapter to register.
     *
     * @returns The registered adapter
     */
    static async register(adapter: AdapterDescriptor): Promise<AdapterDescriptor>;
    /**
     * Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
     *
     * @param options `Adapter.register`.
     *
     * @returns The registered adapter
     */
    static async register(options: AdapterRegisterOptions): Promise<AdapterDescriptor>;
    /**
     * Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
     *
     * @param options `Adapter.register`.
     *
     * @returns The registered adapter
     */
    static async register(...args: unknown[]): Promise<AdapterDescriptor> {
        const options: AdapterRegisterOptions =
            args.length === 1 && isAdapterRegisterOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ adapter: args[0] } as AdapterRegisterOptions)
            : (() => {
                  throw new TypeError(`register: unsupported arguments`);
              })();
        return new AdapterAPI(this.configuration).register(options);
    }

    /**
     * Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
     *
     * @param id The adapter id.
     *
     * @returns Whether an adapter was removed
     */
    static async unregister(id: string): Promise<boolean>;
    /**
     * Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @returns Whether an adapter was removed
     */
    static async unregister(options: AdapterIdOptions): Promise<boolean>;
    /**
     * Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @returns Whether an adapter was removed
     */
    static async unregister(...args: unknown[]): Promise<boolean> {
        const options: AdapterIdOptions =
            args.length === 1 && isAdapterIdOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ id: args[0] } as AdapterIdOptions)
            : (() => {
                  throw new TypeError(`unregister: unsupported arguments`);
              })();
        return (await new AdapterAPI(this.configuration).unregister(options)).value;
    }
}
