// Installs the native Node-API library used by `@tochii/osb-sdk-js/native`.
//
// The native library is not bundled in the npm tarball. This script looks for
// the version- and target-suffixed artifact in the repository's `libs/native/`
// directory first (useful in a workspace checkout), then downloads it from the
// matching GitHub release. Package managers often disable lifecycle scripts by
// default; enable postinstall scripts when using the `/native` entry point.
'use strict';

const fs = require('node:fs');
const http = require('node:http');
const https = require('node:https');
const path = require('node:path');

const packageDir = path.dirname(__dirname);
const version = JSON.parse(fs.readFileSync(path.join(packageDir, 'package.json'), 'utf8')).version;

function detectTarget() {
  const os =
    process.platform === 'win32'
      ? 'windows'
      : process.platform === 'darwin'
        ? 'macos'
        : process.platform === 'linux'
          ? 'linux'
          : undefined;
  const arch =
    process.arch === 'x64'
      ? 'x64'
      : process.arch === 'ia32'
        ? 'x86'
        : process.arch === 'arm64'
          ? 'arm64'
          : process.arch === 'arm'
            ? 'arm'
            : undefined;
  return os && arch ? `${os}-${arch}` : undefined;
}

function extensionForTarget(target) {
  if (target.startsWith('windows-')) return 'dll';
  if (target.startsWith('macos-')) return 'dylib';
  return 'so';
}

function artifactName(target) {
  return `osb_native_js-${version}-${target}.${extensionForTarget(target)}`;
}

function installedName(target) {
  return `osb_native_js.${extensionForTarget(target)}`;
}

function repoRoots() {
  const roots = [];
  const candidates = [path.resolve(packageDir, '..', '..'), process.cwd()];
  for (const candidate of candidates) {
    // Resolve workspace symlinks so packages/js points at the checkout root.
    try {
      const real = fs.realpathSync(candidate);
      if (!roots.includes(real)) roots.push(real);
    } catch {
      // Ignore missing paths.
    }
  }
  return roots;
}

function download(url, destination, redirects = 5) {
  return new Promise((resolve, reject) => {
    const client = url.startsWith('http://') ? http : https;
    const request = client.get(
      url,
      { headers: { 'user-agent': `osb-sdk-js/${version}` } },
      response => {
        const status = response.statusCode ?? 0;
        if (status >= 300 && status < 400 && response.headers.location) {
          response.resume();
          if (redirects <= 0) {
            reject(new Error(`too many redirects downloading ${url}`));
            return;
          }
          const next = new URL(response.headers.location, url).toString();
          download(next, destination, redirects - 1).then(resolve, reject);
          return;
        }
        if (status !== 200) {
          response.resume();
          reject(new Error(`HTTP ${status} downloading ${url}`));
          return;
        }
        fs.mkdirSync(path.dirname(destination), { recursive: true });
        const temporary = `${destination}.download`;
        const file = fs.createWriteStream(temporary);
        response.pipe(file);
        file.on('finish', () => {
          file.close(error => {
            if (error) {
              fs.rmSync(temporary, { force: true });
              reject(error);
              return;
            }
            fs.renameSync(temporary, destination);
            resolve();
          });
        });
        file.on('error', error => {
          fs.rmSync(temporary, { force: true });
          reject(error);
        });
      }
    );
    request.setTimeout(60_000, () => {
      request.destroy(new Error(`timed out downloading ${url}`));
    });
    request.on('error', reject);
  });
}

function removeLegacyAddon(directory) {
  fs.rmSync(path.join(directory, 'osb_native_js.node'), { force: true });
}

async function main() {
  if (process.env.OSBTK_SKIP_NATIVE_POSTINSTALL) {
    console.log('osb-sdk-js: skipping native library installation');
    return;
  }
  const target = detectTarget();
  if (!target) {
    console.warn(
      `osb-sdk-js: no native library target for ${process.platform}/${process.arch}; skipping`
    );
    return;
  }
  const fileName = artifactName(target);
  const directory = path.join(packageDir, 'native', target);
  const destination = path.join(directory, installedName(target));
  const stamp = path.join(directory, 'artifact.txt');

  for (const root of repoRoots()) {
    const source = path.join(root, 'libs', 'native', fileName);
    if (!fs.existsSync(source)) continue;
    fs.mkdirSync(path.dirname(destination), { recursive: true });
    fs.copyFileSync(source, destination);
    fs.writeFileSync(stamp, `${fileName}\n`, 'utf8');
    removeLegacyAddon(directory);
    console.log(`osb-sdk-js: installed native library ${fileName} from ${source}`);
    return;
  }
  if (
    fs.existsSync(destination) &&
    fs.existsSync(stamp) &&
    fs.readFileSync(stamp, 'utf8').trim() === fileName
  ) {
    removeLegacyAddon(directory);
    return;
  }

  const override = process.env.OSBTK_NATIVE_URL;
  const urls = override
    ? [override]
    : [
        `https://github.com/tochiResources/osb-toolkit/releases/download/v${version}/${fileName}`,
        `https://github.com/tochiResources/osb-toolkit/releases/latest/download/${fileName}`,
      ];
  const failures = [];
  for (const url of urls) {
    try {
      await download(url, destination);
      fs.writeFileSync(stamp, `${fileName}\n`, 'utf8');
      removeLegacyAddon(directory);
      console.log(`osb-sdk-js: downloaded native library ${fileName} from ${url}`);
      return;
    } catch (error) {
      failures.push(`${url}: ${error instanceof Error ? error.message : String(error)}`);
    }
  }
  throw new Error(
    `osb-sdk-js: unable to install the native library ${fileName} for ${target}.\n` +
      `Tried:\n${failures.map(line => `  - ${line}`).join('\n')}\n` +
      'Build it locally with `yarn build:js-native:release`, copy a matching file into ' +
      'libs/native/, or set OSBTK_NATIVE_URL.'
  );
}

main().catch(error => {
  console.error(error instanceof Error ? error.message : String(error));
  process.exitCode = 1;
});
