// Installs the native library used by `@tochii/osb-sdk-js/native`: the shared
// `osb_native` library every native osbTK SDK loads (it also registers the
// Node-API module the JS loader opens with `process.dlopen`).
//
// The native library is not bundled in the npm tarball. Inside a repository
// checkout nothing is installed: the loader uses the cargo build output
// (`cargo build -p osb-native --release`) directly. Otherwise the version- and
// target-suffixed artifact is downloaded from the matching GitHub release.
// Package managers often disable lifecycle scripts by default; enable
// postinstall scripts when using the `/native` entry point.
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
    return `osb_native-${version}-${target}.${extensionForTarget(target)}`;
}

function installedName(target) {
    return target.startsWith('windows-')
        ? 'osb_native.dll'
        : `libosb_native.${extensionForTarget(target)}`;
}

/** The repository checkout containing this package, when installed from one. */
function checkoutRoot() {
    let directory;
    try {
        // Resolve workspace symlinks so packages/js points at the checkout root.
        directory = fs.realpathSync(packageDir);
    } catch {
        return undefined;
    }
    for (;;) {
        if (fs.existsSync(path.join(directory, 'crates', 'osb-native', 'Cargo.toml'))) {
            return directory;
        }
        const parent = path.dirname(directory);
        if (parent === directory) return undefined;
        directory = parent;
    }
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

    const checkout = process.env.OSBTK_NATIVE_URL ? undefined : checkoutRoot();
    if (checkout) {
        // A checkout loads `target/{release,debug}` directly; drop any installed
        // copy so it can never shadow a fresh cargo build.
        fs.rmSync(destination, { force: true });
        fs.rmSync(stamp, { force: true });
        console.log(
            `osb-sdk-js: repository checkout at ${checkout}; the native transport loads the cargo-built osb_native library`
        );
        return;
    }
    if (
        fs.existsSync(destination) &&
        fs.existsSync(stamp) &&
        fs.readFileSync(stamp, 'utf8').trim() === fileName
    ) {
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
            console.log(`osb-sdk-js: downloaded native library ${fileName} from ${url}`);
            return;
        } catch (error) {
            failures.push(`${url}: ${error instanceof Error ? error.message : String(error)}`);
        }
    }
    throw new Error(
        `osb-sdk-js: unable to install the native library ${fileName} for ${target}.\n` +
            `Tried:\n${failures.map(line => `  - ${line}`).join('\n')}\n` +
            'Build it with `cargo build -p osb-native --release` and set OSBTK_NATIVE_PATH to it, ' +
            'or set OSBTK_NATIVE_URL.'
    );
}

main().catch(error => {
    console.error(error instanceof Error ? error.message : String(error));
    process.exitCode = 1;
});
