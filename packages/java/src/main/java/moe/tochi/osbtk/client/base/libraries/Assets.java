package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AssetsAPI;
import moe.tochi.osbtk.model.AssetCopyEntry;
import moe.tochi.osbtk.model.AssetCopyPlan;
import moe.tochi.osbtk.model.AssetCopyPlanRequest;
import moe.tochi.osbtk.model.AssetCopyRequest;
import moe.tochi.osbtk.model.AssetManifest;
import moe.tochi.osbtk.model.AssetManifestEntry;
import moe.tochi.osbtk.model.AssetManifestRequest;
import moe.tochi.osbtk.model.AssetSource;
import moe.tochi.osbtk.model.IntResult;
import moe.tochi.osbtk.client.AssetCopyOptions;
import moe.tochi.osbtk.client.AssetCopyPlanOptions;
import moe.tochi.osbtk.client.AssetManifestOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Assets` base client.
 */
public abstract class Assets {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Run a copy plan, creating target folders. Returns the number of files copied.
     *
     * @param entries The copies to run (from `Assets.copyPlan`).
     *
     * @return The number of files copied
     */
    public static moe.tochi.osbtk.model.IntResult copy(List<AssetCopyEntry> entries) throws ApiException {
        return copy(AssetCopyOptions.builder().entries(entries).build());
    }

    /**
     * Run a copy plan, creating target folders. Returns the number of files copied.
     *
     * @param options `Assets.copy`.
     *
     * @return The number of files copied
     */
    public static moe.tochi.osbtk.model.IntResult copy(AssetCopyOptions options) throws ApiException {
        return new AssetsAPI(configuration()).copy(new AssetCopyRequest()
            .entries(options.entries));
    }

    /**
     * Resolve a manifest into absolute copies from the project root to the mapset root.
     *
     * @param entries The manifest entries.
     * @param projectRoot The absolute project root.
     * @param mapsetRoot The absolute mapset root.
     *
     * @return The copies
     */
    public static moe.tochi.osbtk.model.AssetCopyPlan copyPlan(List<AssetManifestEntry> entries, String projectRoot, String mapsetRoot) throws ApiException {
        return copyPlan(AssetCopyPlanOptions.builder().entries(entries).projectRoot(projectRoot).mapsetRoot(mapsetRoot).build());
    }

    /**
     * Resolve a manifest into absolute copies from the project root to the mapset root.
     *
     * @param options `Assets.copyPlan`.
     *
     * @return The copies
     */
    public static moe.tochi.osbtk.model.AssetCopyPlan copyPlan(AssetCopyPlanOptions options) throws ApiException {
        return new AssetsAPI(configuration()).copyPlan(new AssetCopyPlanRequest()
            .entries(options.entries)
            .mapsetRoot(options.mapsetRoot)
            .projectRoot(options.projectRoot));
    }

    /**
     * Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
     *
     * @param assets The project assets.
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.AssetManifest manifest(List<AssetSource> assets) throws ApiException {
        return manifest(AssetManifestOptions.builder().assets(assets).build());
    }

    /**
     * Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
     *
     * @param assets The project assets.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.AssetManifest manifest(List<AssetSource> assets, AssetManifestOptions.Builder options) throws ApiException {
        return manifest(options.assets(assets).build());
    }

    /**
     * Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
     *
     * @param options `Assets.manifest`.
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.AssetManifest manifest(AssetManifestOptions options) throws ApiException {
        return new AssetsAPI(configuration()).manifest(new AssetManifestRequest()
            .assets(options.assets)
            .sbPrefix(options.sbPrefix));
    }
}
