import type { Configuration } from '../../../runtime';
import { EngineAPI } from '../../../api/core/EngineAPI';
import { syncBridgeCall } from '../../../bridge';
import { VersionResultFromJSON } from '../../../models/api/core/VersionResult';

/**
 * The stateless osbClient `Engine` base client.
 */
export abstract class Engine {
    /** The stateless native bridge configuration resolved by the `Engine` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Engine` must be bound to a stateless native bridge.');
    }

    /** The generated `Engine` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Engine` must be bound to a stateless native bridge.');
    }

    /**
     * Return the native osbTK engine version string.
     *
     * @returns The runtime version
     */
    static async version(): Promise<string> {
        return (await new EngineAPI(this.configuration).version()).version;
    }

    /**
     * Return the native osbTK engine version string.
     *
     * Synchronous variant of `version`.
     *
     * @returns The runtime version
     */
    static versionSync(): string {
        return (syncBridgeCall(this.configuration, 'Engine.version', {}, VersionResultFromJSON)).version;
    }
}
