import type { Configuration } from '../../../../runtime';
import { AdapterAPI } from '../../../../api/interop/AdapterAPI';
import { syncBridgeCall } from '../../../../bridge';
import type { AdapterDescriptor } from '../../../../models/interop/AdapterDescriptor';
import type { AdapterList } from '../../../../models/interop/AdapterList';
import { AdapterDescriptorFromJSON } from '../../../../models/interop/AdapterDescriptor';
import { AdapterIdRequestToJSON } from '../../../../models/api/interop/AdapterIdRequest';
import { AdapterListFromJSON } from '../../../../models/interop/AdapterList';
import { AdapterRegisterRequestToJSON } from '../../../../models/api/interop/AdapterRegisterRequest';
import { BoolResultFromJSON } from '../../../../models/api/core/BoolResult';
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
     * Get an adapter by id.
     *
     * Synchronous variant of `get`.
     *
     * @param id The adapter id.
     *
     * @returns The adapter
     */
    static getSync(id: string): AdapterDescriptor;
    /**
     * Get an adapter by id.
     *
     * Synchronous variant of `get`.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @returns The adapter
     */
    static getSync(options: AdapterIdOptions): AdapterDescriptor;
    /**
     * Get an adapter by id.
     *
     * Synchronous variant of `get`.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @returns The adapter
     */
    static getSync(...args: unknown[]): AdapterDescriptor {
        const options: AdapterIdOptions =
            args.length === 1 && isAdapterIdOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ id: args[0] } as AdapterIdOptions)
            : (() => {
                  throw new TypeError(`get: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Adapter.get', AdapterIdRequestToJSON(options), AdapterDescriptorFromJSON);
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
     * List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.
     *
     * Synchronous variant of `list`.
     *
     * @returns The adapters
     */
    static listSync(): AdapterList {
        return syncBridgeCall(this.configuration, 'Adapter.list', {}, AdapterListFromJSON);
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
     * Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
     *
     * Synchronous variant of `register`.
     *
     * @param adapter The adapter to register.
     *
     * @returns The registered adapter
     */
    static registerSync(adapter: AdapterDescriptor): AdapterDescriptor;
    /**
     * Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
     *
     * Synchronous variant of `register`.
     *
     * @param options `Adapter.register`.
     *
     * @returns The registered adapter
     */
    static registerSync(options: AdapterRegisterOptions): AdapterDescriptor;
    /**
     * Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
     *
     * Synchronous variant of `register`.
     *
     * @param options `Adapter.register`.
     *
     * @returns The registered adapter
     */
    static registerSync(...args: unknown[]): AdapterDescriptor {
        const options: AdapterRegisterOptions =
            args.length === 1 && isAdapterRegisterOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ adapter: args[0] } as AdapterRegisterOptions)
            : (() => {
                  throw new TypeError(`register: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Adapter.register', AdapterRegisterRequestToJSON(options), AdapterDescriptorFromJSON);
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

    /**
     * Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
     *
     * Synchronous variant of `unregister`.
     *
     * @param id The adapter id.
     *
     * @returns Whether an adapter was removed
     */
    static unregisterSync(id: string): boolean;
    /**
     * Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
     *
     * Synchronous variant of `unregister`.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @returns Whether an adapter was removed
     */
    static unregisterSync(options: AdapterIdOptions): boolean;
    /**
     * Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
     *
     * Synchronous variant of `unregister`.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @returns Whether an adapter was removed
     */
    static unregisterSync(...args: unknown[]): boolean {
        const options: AdapterIdOptions =
            args.length === 1 && isAdapterIdOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ id: args[0] } as AdapterIdOptions)
            : (() => {
                  throw new TypeError(`unregister: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Adapter.unregister', AdapterIdRequestToJSON(options), BoolResultFromJSON)).value;
    }
}
