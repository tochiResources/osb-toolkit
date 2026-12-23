#!/usr/bin/env -S tsx
import { pruneNativeAddonLibs } from './native-addon';
// Removes native library artifacts from libs/native that do not belong to the
// current @tochii/osb-sdk-js version. Used by the dbx afterVersion hook and by
// the native library build.
import { packageVersions } from './sdk-targets';

const dryRun = process.argv.includes('--dry-run');
const version = packageVersions().js;
const removed = pruneNativeAddonLibs(version, { dryRun });
if (removed.length === 0) {
  console.log(`native: no stale native libraries (${version})`);
} else {
  console.log(
    `native: ${dryRun ? 'would remove' : 'removed'} ${removed.length} stale native libraries for ${version}: ${removed.join(', ')}`
  );
}
