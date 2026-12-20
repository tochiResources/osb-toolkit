// Benchmark: per-call transport cost and four storyboard-sized native operations.
//
// Times `Engine.version` (the smallest call: what crossing into the WASM engine
// and decoding the result costs) and `Parsing.parseOsb`, `Diagnostics.diagnoseOsb`,
// `Optimize.optimizeOsb` and the export (the parsed `Storyboard` model back to
// `.osb` text with `IO.exportStoryboard`, then written to a file) on one
// storyboard: the `.osb` file at
// OSBTK_BENCH_OSB, or a generated one of OSBTK_BENCH_SPRITES sprites (default
// 4,000) with OSBTK_BENCH_COMMANDS commands each (default 24). OSBTK_BENCH_RUNS
// (default 7), OSBTK_BENCH_WARMUPS (default 1) and OSBTK_BENCH_VERSION_CALLS
// (default 10,000) set the timing. Prints one `BENCH {json}` line; `yarn bench`
// runs every SDK's benchmark over several scenarios and tabulates them.
//
// Run from the repository root:
//   yarn tsx examples/typescript/benchmark/benchmark.ts

import { readFileSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { performance } from 'node:perf_hooks';

import { client } from '@tochii/osb-sdk-js';

function setting(name: string, fallback: number): number {
  const value = Number.parseInt(process.env[name] ?? '', 10);
  return Number.isNaN(value) ? fallback : value;
}

const RUNS = Math.max(1, setting('OSBTK_BENCH_RUNS', 7));
const WARMUPS = setting('OSBTK_BENCH_WARMUPS', 1);
const VERSION_CALLS = setting('OSBTK_BENCH_VERSION_CALLS', 10000);

/** The OSBTK_BENCH_OSB file, or the generated storyboard every SDK's benchmark builds the same way. */
function storyboard(): string {
  const path = process.env.OSBTK_BENCH_OSB;
  if (path) return readFileSync(path, 'utf8');
  const sprites = setting('OSBTK_BENCH_SPRITES', 4000);
  const commands = setting('OSBTK_BENCH_COMMANDS', 24);
  const lines = ['[Events]'];
  for (let i = 0; i < sprites; i++) {
    lines.push(`Sprite,Foreground,Centre,"sb/p${i % 50}.png",320,240`);
    for (let k = 0; k < commands; k++) {
      const c = Math.floor(k / 2);
      const s = i * 10 + c * 500;
      lines.push(
        k % 2 === 0
          ? ` F,0,${s},${s + 500},0,1`
          : ` M,1,${s},${s + 500},${c},${c * 2},${c + 10},${c * 3}`
      );
    }
  }
  return `${lines.join('\n')}\n`;
}

/** The median of `RUNS` timed runs after the warm-ups, in milliseconds. */
async function median(action: () => unknown): Promise<number> {
  for (let i = 0; i < WARMUPS; i++) await action();
  const runs: number[] = [];
  for (let i = 0; i < RUNS; i++) {
    const start = performance.now();
    await action();
    runs.push(performance.now() - start);
  }
  return runs.sort((a, b) => a - b)[Math.floor(RUNS / 2)]!;
}

async function main(): Promise<void> {
  const osb = storyboard();
  const optimizeOptions = {
    deduplicate: true,
    removeRedundant: false,
    mergeAdjacent: false,
    splitThreshold: null,
    flattenLoops: false,
    flattenTriggers: false,
    deduplicateSprites: false,
    sortSprites: false,
  };

  const versionMs = await median(() => {
    for (let i = 0; i < VERSION_CALLS; i++) client.version();
  });
  const parseMs = await median(() => client.parsing.parseOsb(osb));
  const diagnoseMs = await median(() => client.diagnostics.diagnoseOsb(osb));
  const optimizeMs = await median(() => client.optimize.optimizeOsb(osb, optimizeOptions));

  // The export starts from the parsed model, the way a script that builds or
  // edits a storyboard ends: model -> .osb text -> file.
  const model = await client.parsing.parseStoryboard(osb);
  const exportPath = join(tmpdir(), `osbtk-bench-${process.pid}.osb`);
  const exportMs = await median(async () => {
    const text = await client.io.exportStoryboard(model);
    await client.io.writeString(exportPath, text);
  });
  rmSync(exportPath, { force: true });

  const result = {
    sdk: 'typescript',
    versionUs: +((versionMs * 1000) / VERSION_CALLS).toFixed(2),
    parseOsbMs: +parseMs.toFixed(1),
    diagnoseOsbMs: +diagnoseMs.toFixed(1),
    optimizeOsbMs: +optimizeMs.toFixed(1),
    exportOsbMs: +exportMs.toFixed(1),
  };
  console.log(`BENCH ${JSON.stringify(result)}`);
}

void main();
