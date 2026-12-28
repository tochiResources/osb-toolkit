import { cpSync, existsSync } from 'node:fs';
import { dirname, join } from 'node:path';

import { ensureDir, type SdkTarget } from './sdk-targets';

/**
 * The JS SDK's `/native` entry loads the same shared `osb_native` library as
 * every other native SDK (it also registers a Node-API module). Releases
 * publish it per target as a version- and target-suffixed asset, which the
 * `@tochii/osb-sdk-js` postinstall script downloads.
 */
export function nativeReleaseAssetName(version: string, target: SdkTarget): string {
    const extension = target.os === 'windows' ? 'dll' : target.os === 'macos' ? 'dylib' : 'so';
    return `osb_native-${version}-${target.id}.${extension}`;
}

/**
 * Stages `<targetDir>/native-addon/<asset>` from the target's built
 * `osb_native` library and returns its path relative to `targetDir`.
 */
export function stageNativeReleaseAsset(
    version: string,
    target: SdkTarget,
    targetDir: string,
    nativePath: string,
    options: { dryRun?: boolean } = {}
): string {
    if (target.os === 'wasm') throw new Error('The native library is not built for wasm targets');
    const relative = `native-addon/${nativeReleaseAssetName(version, target)}`;
    const destination = join(targetDir, relative);
    if (options.dryRun) {
        console.log(`[dry-run] copy ${nativePath} -> ${destination}`);
        return relative;
    }
    if (!existsSync(nativePath)) {
        throw new Error(`Built native osbTK library not found: ${nativePath}`);
    }
    ensureDir(dirname(destination));
    cpSync(nativePath, destination, { force: true });
    return relative;
}
