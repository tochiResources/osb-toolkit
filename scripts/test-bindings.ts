// `yarn test:bindings`: every native-binding SDK's tests against one build.
//
// Trims the Rust caches (`clean:partial`, which keeps recently used build
// directories), builds the release native library once, then runs each
// `test:<sdk>` script with `OSBTK_NATIVE_READY` set so none of them builds
// again. Stops at the first failing SDK and prints how long each step took.
// Either way it ends by stopping the .NET build servers, so the run leaves no
// processes behind.
import { spawnSync } from 'node:child_process';

const steps = [
    'clean:partial',
    'build:native:only',
    'test:csharp',
    'test:sdk',
    'test:cpp',
    'test:python',
    'test:go',
    'test:java',
    'test:wasm',
];

const env = { ...process.env, OSBTK_NATIVE_READY: '1', MSBUILDDISABLENODEREUSE: '1' };

/** Stops the MSBuild and compiler servers the C# and C++ steps may start. */
function stopBuildServers(): void {
    spawnSync('dotnet', ['build-server', 'shutdown'], {
        stdio: 'ignore',
        shell: process.platform === 'win32',
    });
}
process.on('SIGINT', () => {
    stopBuildServers();
    process.exit(130);
});
const timings: string[] = [];
for (const step of steps) {
    const start = performance.now();
    const result = spawnSync('yarn', [step], {
        stdio: 'inherit',
        shell: process.platform === 'win32',
        env: step === 'build:native:only' ? process.env : env,
    });
    timings.push(`${step}: ${((performance.now() - start) / 1000).toFixed(1)} s`);
    if (result.status !== 0) {
        console.error(`test:bindings: ${step} failed\n  ${timings.join('\n  ')}`);
        stopBuildServers();
        process.exit(result.status ?? 1);
    }
}
stopBuildServers();
console.log(`test:bindings: all passed\n  ${timings.join('\n  ')}`);
