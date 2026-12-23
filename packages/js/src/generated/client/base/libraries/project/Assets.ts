import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { AssetsAPI } from '../../../../api/project/AssetsAPI';
import type { AssetCopyEntry } from '../../../../models/project/AssetCopyEntry';
import type { AssetCopyPlan } from '../../../../models/project/AssetCopyPlan';
import type { AssetManifest } from '../../../../models/project/AssetManifest';
import type { AssetManifestEntry } from '../../../../models/project/AssetManifestEntry';
import type { AssetSource } from '../../../../models/project/AssetSource';
import type { IntResult } from '../../../../models/api/core/IntResult';
import type { AssetCopyOptions, AssetCopyPlanOptions, AssetManifestOptions } from '../../../options';
import { isAssetCopyOptions, isAssetCopyPlanOptions, isAssetManifestOptions } from '../../../options';

/**
 * The stateless osbClient `Assets` base client.
 */
export abstract class Assets {
    /** The stateless native bridge configuration resolved by the `Assets` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Assets` must be bound to a stateless native bridge.');
    }

    /** The generated `Assets` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Assets` must be bound to a stateless native bridge.');
    }

    /**
     * Run a copy plan, creating target folders. Returns the number of files copied.
     *
     * @param entries The copies to run (from `Assets.copyPlan`).
     *
     * @returns The number of files copied
     */
    static copy(entries: AssetCopyEntry[]): IntResult;
    /**
     * Run a copy plan, creating target folders. Returns the number of files copied.
     *
     * @param options `Assets.copy`.
     *
     * @returns The number of files copied
     */
    static copy(options: AssetCopyOptions): IntResult;
    /**
     * Run a copy plan, creating target folders. Returns the number of files copied.
     *
     * @param options `Assets.copy`.
     *
     * @returns The number of files copied
     */
    static copy(...args: unknown[]): IntResult {
        const options: AssetCopyOptions =
            args.length === 1 && isAssetCopyOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ entries: args[0] } as AssetCopyOptions)
            : (() => {
                  throw new TypeError(`copy: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AssetsAPI(this.configuration).copy(options));
    }

    /**
     * Resolve a manifest into absolute copies from the project root to the mapset root.
     *
     * @param entries The manifest entries.
     * @param projectRoot The absolute project root.
     * @param mapsetRoot The absolute mapset root.
     *
     * @returns The copies
     */
    static copyPlan(entries: AssetManifestEntry[], projectRoot: string, mapsetRoot: string): AssetCopyPlan;
    /**
     * Resolve a manifest into absolute copies from the project root to the mapset root.
     *
     * @param options `Assets.copyPlan`.
     *
     * @returns The copies
     */
    static copyPlan(options: AssetCopyPlanOptions): AssetCopyPlan;
    /**
     * Resolve a manifest into absolute copies from the project root to the mapset root.
     *
     * @param options `Assets.copyPlan`.
     *
     * @returns The copies
     */
    static copyPlan(...args: unknown[]): AssetCopyPlan {
        const options: AssetCopyPlanOptions =
            args.length === 1 && isAssetCopyPlanOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ entries: args[0], projectRoot: args[1], mapsetRoot: args[2] } as AssetCopyPlanOptions)
            : (() => {
                  throw new TypeError(`copyPlan: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AssetsAPI(this.configuration).copyPlan(options));
    }

    /**
     * Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
     *
     * @param assets The project assets.
     *
     * @returns The manifest
     */
    static manifest(assets: AssetSource[]): AssetManifest;
    /**
     * Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
     *
     * @param assets The project assets.
     * @param options The remaining options (`sbPrefix`).
     *
     * @returns The manifest
     */
    static manifest(assets: AssetSource[], options?: Omit<AssetManifestOptions, 'assets'>): AssetManifest;
    /**
     * Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
     *
     * @param options `Assets.manifest`.
     *
     * @returns The manifest
     */
    static manifest(options: AssetManifestOptions): AssetManifest;
    /**
     * Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
     *
     * @param options `Assets.manifest`.
     *
     * @returns The manifest
     */
    static manifest(...args: unknown[]): AssetManifest {
        const options: AssetManifestOptions =
            args.length === 1 && isAssetManifestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ assets: args[0] } as AssetManifestOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), assets: args[0] } as AssetManifestOptions)
            : (() => {
                  throw new TypeError(`manifest: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AssetsAPI(this.configuration).manifest(options));
    }
}
