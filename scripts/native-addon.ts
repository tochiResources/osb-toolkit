import { cpSync, existsSync, readdirSync, rmSync } from 'node:fs';
import { dirname, join } from 'node:path';

import {
  allTargets,
  cargoBuildArgs,
  cargoBuildDir,
  ensureDir,
  hostRustTriple,
  hostTarget,
  packageVersions,
  root,
  run,
  type Profile,
  type SdkTarget,
} from './sdk-targets';

export const nativeLibsDir = join(root, 'libs', 'native');

export function nativeAddonTargets(): SdkTarget[] {
  return allTargets().filter(target => target.os !== 'wasm');
}

export function nativeAddonExtension(target: SdkTarget): 'dll' | 'dylib' | 'so' {
  switch (target.os) {
    case 'windows':
      return 'dll';
    case 'macos':
      return 'dylib';
    default:
      return 'so';
  }
}

/** Version- and target-suffixed release/download filename (native extension, never `.node`). */
export function nativeAddonArtifactName(version: string, target: SdkTarget): string {
  return `osb_native_js-${version}-${target.id}.${nativeAddonExtension(target)}`;
}

/** Filename installed under the package's `native/<target>/` directory. */
export function nativeAddonFileName(target: SdkTarget): string {
  return `osb_native_js.${nativeAddonExtension(target)}`;
}

/** Filename Cargo produces in the target directory for the `osb-native-js` crate. */
export function nativeAddonLibraryName(target: SdkTarget): string {
  switch (target.os) {
    case 'windows':
      return 'osb_native_js.dll';
    case 'macos':
      return 'libosb_native_js.dylib';
    default:
      return 'libosb_native_js.so';
  }
}

/**
 * Removes legacy unsuffixed and older-version native library files from
 * `libs/native`, keeping every target of the current version.
 */
export function pruneNativeAddonLibs(
  version: string,
  options: { dryRun?: boolean } = {}
): string[] {
  if (!existsSync(nativeLibsDir)) return [];
  const keep = new Set(
    nativeAddonTargets().map(target => nativeAddonArtifactName(version, target))
  );
  const removed: string[] = [];
  for (const entry of readdirSync(nativeLibsDir, { withFileTypes: true })) {
    if (!entry.isFile() || !entry.name.startsWith('osb_native_js')) continue;
    if (keep.has(entry.name)) continue;
    removed.push(entry.name);
    if (!options.dryRun) rmSync(join(nativeLibsDir, entry.name), { force: true });
  }
  return removed.sort();
}

export interface BuiltNativeAddon {
  artifactPath: string;
  fileName: string;
  /** Path relative to a target output directory, when staged. */
  stagedRelative?: string;
}

/** Builds the Node-API native library for `target` into `libs/native/`. */
export function buildNativeAddon(
  target: SdkTarget,
  profile: Profile,
  options: { dryRun?: boolean; stageDir?: string } = {}
): BuiltNativeAddon {
  if (target.os === 'wasm') throw new Error('The native library is not built for wasm targets');
  const version = packageVersions().js;
  const fileName = nativeAddonArtifactName(version, target);
  const artifactPath = join(nativeLibsDir, fileName);
  const stagedRelative = options.stageDir ? `native-addon/${fileName}` : undefined;
  if (options.dryRun) {
    console.log(
      `[dry-run] build osb-native-js for ${target.id}, prune old libs/native entries, copy -> ${artifactPath}`
    );
    return { artifactPath, fileName, stagedRelative };
  }

  const hostTriple = hostRustTriple();
  run('cargo', cargoBuildArgs(['osb-native-js'], target, profile, hostTriple), { cwd: root });
  const source = join(cargoBuildDir(target, profile, hostTriple), nativeAddonLibraryName(target));
  if (!existsSync(source)) {
    throw new Error(`Built native osbTK JS library not found: ${source}`);
  }
  ensureDir(nativeLibsDir);
  pruneNativeAddonLibs(version);
  cpSync(source, artifactPath, { force: true });

  // Remove the legacy unversioned copies that used to be bundled directly.
  rmSync(join(root, 'packages', 'js', 'dist', 'osb_native_js.node'), { force: true });
  rmSync(join(root, 'target', profile, 'osb_native_js.node'), { force: true });

  if (options.stageDir) {
    const stagedPath = join(options.stageDir, 'native-addon', fileName);
    ensureDir(dirname(stagedPath));
    cpSync(artifactPath, stagedPath, { force: true });
  }
  if (target.id === hostTarget().id) {
    installHostAddon();
  }
  return { artifactPath, fileName, stagedRelative };
}

/** Runs the package postinstall for the host target so local `/native` uses the new library. */
export function installHostAddon(): void {
  const jsDir = join(root, 'packages', 'js');
  const postinstall = join(jsDir, 'scripts', 'postinstall.cjs');
  if (existsSync(postinstall)) {
    run(process.execPath, [postinstall], { cwd: jsDir });
  }
  rmSync(join(jsDir, 'native', 'osb_native_js.node'), { force: true });
  rmSync(join(root, 'packages', 'js', 'dist', 'osb_native_js.node'), { force: true });
}
