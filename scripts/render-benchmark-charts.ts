#!/usr/bin/env -S tsx
// Renders the benchmark results as standalone SVG charts for sharing/chat.
// Outputs to docs/public/benchmark-charts/ and artifacts/charts/.
import { copyFileSync, mkdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join, resolve } from 'node:path';

interface OverallMetric {
    medianMs: number;
    ratio: number;
}

interface OverallSdk {
    id: string;
    title: string;
    rank: number;
    overallRatio: number;
    metrics: Record<string, OverallMetric>;
}

interface ScenarioResult {
    parseOsbMs: number;
    diagnoseOsbMs: number;
    optimizeOsbMs: number;
    exportOsbMs?: number;
    videoMsPerFrame?: number;
    videoMsPerSecond?: number;
}

interface BenchmarkData {
    machine: string;
    generatedAt: string;
    overall?: {
        scenarios: string[];
        winner: string;
        sdks: OverallSdk[];
    };
    scenarios: Array<{
        id: string;
        name: string;
        commands: number;
        bytes: number;
        results: Record<string, ScenarioResult>;
    }>;
}

const root = resolve('.');
const data = JSON.parse(
    readFileSync(join(root, 'docs', '.vitepress', 'data', 'benchmarks.json'), 'utf8')
) as BenchmarkData;

const METRICS = [
    { key: 'parseOsbMs', label: 'Parsing.parseOsb' },
    { key: 'diagnoseOsbMs', label: 'Diagnostics.diagnoseOsb' },
    { key: 'optimizeOsbMs', label: 'Optimize.optimizeOsb' },
    { key: 'exportOsbMs', label: 'IO.exportStoryboard + write' },
    { key: 'videoMsPerFrame', label: 'Media.exportStoryboardVideo / frame' },
    { key: 'videoMsPerSecond', label: 'Media.exportStoryboardVideo / second' },
] as const;

type MetricKey = (typeof METRICS)[number]['key'];

const SDK_COLORS: Record<string, string> = {
    rust: '#f7c948',
    typescript: '#60a5fa',
    cpp: '#f59e0b',
    csharp: '#34d399',
    java: '#f472b6',
    python: '#38bdf8',
    go: '#fb923c',
};
const FALLBACK_COLORS = ['#a78bfa', '#f87171', '#2dd4bf', '#c084fc', '#facc15'];
const SHORT_TITLES: Record<string, string> = {
    rust: 'Rust',
    typescript: 'TypeScript',
    cpp: 'C++',
    csharp: 'C#',
    java: 'Java',
    python: 'Python',
    go: 'Go',
};
const FONT = "'Segoe UI', system-ui, -apple-system, sans-serif";
const BG = '#0b1020';
const CARD = '#111936';
const CARD_BORDER = '#1e293b';
const TEXT = '#f1f5f9';
const MUTED = '#94a3b8';
const GRID = '#1f2a44';

function escapeXml(value: string): string {
    return value
        .replaceAll('&', '&amp;')
        .replaceAll('<', '&lt;')
        .replaceAll('>', '&gt;')
        .replaceAll('"', '&quot;')
        .replaceAll("'", '&apos;');
}

function colorOf(sdk: string, index: number): string {
    return SDK_COLORS[sdk] ?? FALLBACK_COLORS[index % FALLBACK_COLORS.length]!;
}

function formatDuration(ms: number): string {
    if (ms >= 1000) return `${(ms / 1000).toFixed(2)} s`;
    if (ms >= 100) return `${ms.toFixed(0)} ms`;
    return `${ms.toFixed(1)} ms`;
}

type CrownTone = 'gold' | 'silver' | 'bronze';

const CROWN_TONES: Record<
    CrownTone,
    {
        id: string;
        stops: [string, string, string];
        stroke: string;
        gem: string;
        base: string;
        highlight: string;
    }
> = {
    gold: {
        id: 'crownGold',
        stops: ['#fff3a3', '#f7c948', '#d99a16'],
        stroke: '#a16207',
        gem: '#fff7cc',
        base: '#b7791f',
        highlight: '#fde68a',
    },
    silver: {
        id: 'crownSilver',
        stops: ['#ffffff', '#cbd5e1', '#94a3b8'],
        stroke: '#475569',
        gem: '#f8fafc',
        base: '#64748b',
        highlight: '#f1f5f9',
    },
    bronze: {
        id: 'crownBronze',
        stops: ['#fcd9b6', '#cd7f32', '#92400e'],
        stroke: '#78350f',
        gem: '#fff7ed',
        base: '#92400e',
        highlight: '#fed7aa',
    },
};

function crownMarkup(x: number, y: number, size = 22, tone: CrownTone = 'gold'): string {
    const scale = size / 24;
    const style = CROWN_TONES[tone];
    return `<g transform="translate(${x} ${y}) scale(${scale})">
    <path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#${style.id})" stroke="${style.stroke}" stroke-width="1.2" stroke-linejoin="round"/>
    <circle cx="12" cy="4" r="1.7" fill="${style.gem}" stroke="${style.stroke}" stroke-width="0.9"/>
    <circle cx="2.7" cy="7.2" r="1.4" fill="${style.gem}" stroke="${style.stroke}" stroke-width="0.8"/>
    <circle cx="21.3" cy="7.2" r="1.4" fill="${style.gem}" stroke="${style.stroke}" stroke-width="0.8"/>
    <rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="${style.base}"/>
    <path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="${style.highlight}" opacity="0.7"/>
  </g>`;
}

function defs(): string {
    const gradients = Object.values(CROWN_TONES)
        .map(
            style => `<linearGradient id="${style.id}" x1="0" y1="0" x2="0" y2="1">
      <stop offset="0" stop-color="${style.stops[0]}"/>
      <stop offset="0.55" stop-color="${style.stops[1]}"/>
      <stop offset="1" stop-color="${style.stops[2]}"/>
    </linearGradient>`
        )
        .join('\n');
    return `<defs>
    ${gradients}
    <linearGradient id="barGold" x1="0" y1="0" x2="1" y2="0">
      <stop offset="0" stop-color="#fde68a"/>
      <stop offset="1" stop-color="#eab308"/>
    </linearGradient>
  </defs>`;
}

function bar(x: number, y: number, width: number, height: number, fill: string, rx = 4): string {
    return `<rect x="${x.toFixed(1)}" y="${y.toFixed(1)}" width="${Math.max(1, width).toFixed(1)}" height="${height}" rx="${rx}" fill="${fill}"/>`;
}

function overallSvg(): string {
    const overall = data.overall;
    if (!overall) throw new Error('benchmarks.json has no overall data yet');
    const width = 940;
    const top = 104;
    const rowHeight = 44;
    const height = top + overall.sdks.length * rowHeight + 54;
    const labelX = 62;
    const chartLeft = 250;
    const chartWidth = 590;
    const maxRatio = Math.max(...overall.sdks.map(row => row.slowdownRatio));
    const scaleMax = Math.max(2, Math.ceil(maxRatio * 2) / 2);
    const ticks = Array.from({ length: 5 }, (_, i) => (scaleMax / 4) * i);
    const rows: string[] = [];
    overall.sdks.forEach((row, index) => {
        const y = top + index * rowHeight;
        const winner = row.id === overall.winner;
        const tone: CrownTone | undefined =
            row.rank === 1
                ? 'gold'
                : row.rank === 2
                  ? 'silver'
                  : row.rank === 3
                    ? 'bronze'
                    : undefined;
        const color = colorOf(row.id, index);
        const ratio = row.slowdownRatio;
        const length = (ratio / scaleMax) * chartWidth;
        rows.push(`<g>
      ${winner ? `<rect x="18" y="${y - 4}" width="${width - 36}" height="${rowHeight - 4}" rx="10" fill="#f7c948" opacity="0.1" stroke="#f7c948" stroke-opacity="0.55"/>` : ''}
      <text x="34" y="${y + 24}" fill="${MUTED}" font-size="13" font-weight="600">${row.rank}</text>
      ${tone ? crownMarkup(labelX - 2, y + 6, 22, tone) : ''}
      <text x="${labelX + (tone ? 28 : 0)}" y="${y + 25}" fill="${TEXT}" font-size="14" font-weight="${tone ? 700 : 500}">${escapeXml(row.title)}</text>
      ${winner ? `<rect x="${width - 112}" y="${y + 8}" width="78" height="20" rx="10" fill="#f7c948" opacity="0.18" stroke="#f7c948" stroke-opacity="0.7"/><text x="${width - 73}" y="${y + 22}" text-anchor="middle" fill="#fde68a" font-size="10.5" font-weight="700" letter-spacing="0.8">WINNER</text>` : ''}
      ${bar(chartLeft, y + 8, winner ? (ratio / scaleMax) * chartWidth : length, 22, winner ? 'url(#barGold)' : color, 6)}
      ${winner ? `<rect x="${chartLeft}" y="${y + 8}" width="${length.toFixed(1)}" height="22" rx="6" fill="none" stroke="#fff7cc" stroke-opacity="0.6"/>` : ''}
      <text x="${chartLeft + length + 10}" y="${y + 24}" fill="${winner ? '#fde68a' : TEXT}" font-size="13" font-weight="${winner ? 700 : 500}">${ratio.toFixed(2)}x</text>
    </g>`);
    });
    const grid = ticks
        .map(tick => {
            const x = chartLeft + (tick / scaleMax) * chartWidth;
            return `<line x1="${x}" y1="${top - 6}" x2="${x}" y2="${height - 50}" stroke="${GRID}" stroke-width="1"/>
        <text x="${x}" y="${height - 30}" text-anchor="middle" fill="${MUTED}" font-size="11">${tick.toFixed(1)}x</text>`;
        })
        .join('\n');
    const scenarioCount = overall.scenarios.length;
    return `<svg xmlns="http://www.w3.org/2000/svg" width="${width}" height="${height}" viewBox="0 0 ${width} ${height}" role="img" aria-labelledby="title desc">
  <title id="title">Overall benchmark comparison</title>
  <desc id="desc">Median normalized slowdown of each SDK across ${scenarioCount} benchmark scenarios.</desc>
  ${defs()}
  <rect width="${width}" height="${height}" rx="18" fill="${BG}"/>
  <rect x="1" y="1" width="${width - 2}" height="${height - 2}" rx="17" fill="none" stroke="${CARD_BORDER}"/>
  <text x="34" y="44" fill="${TEXT}" font-family="${FONT}" font-size="25" font-weight="700">Overall benchmark comparison</text>
  <text x="34" y="70" fill="${MUTED}" font-family="${FONT}" font-size="13">Median per-operation time across ${scenarioCount} completed scenarios, normalized to the fastest SDK in each operation. Lower is better.</text>
  <text x="34" y="90" fill="${MUTED}" font-family="${FONT}" font-size="12" opacity="0.85">Overall score = median of an SDK's six normalized operation ratios · 1.00x = fastest in every operation</text>
  <g font-family="${FONT}">
    ${grid}
    ${rows.join('\n')}
  </g>
  <text x="34" y="${height - 16}" fill="${MUTED}" font-family="${FONT}" font-size="11" opacity="0.75">Generated from osbTK benchmarks · ${escapeXml(data.machine)}</text>
</svg>
`;
}

function smallMultiples(
    title: string,
    subtitle: string,
    panels: Array<{
        title: string;
        rows: Array<{ id: string; title: string; ratio: number; detail: string }>;
    }>,
    footer: string
): string {
    const columns = 2;
    const panelWidth = 566;
    const panelHeight = 224;
    const gapX = 24;
    const gapY = 18;
    const marginX = 30;
    const top = 102;
    const rowsCount = Math.max(1, ...panels.map(panel => panel.rows.length));
    const panelHeightUsed = Math.max(panelHeight, 58 + rowsCount * 24);
    const rows = Math.ceil(panels.length / columns);
    const width = marginX * 2 + columns * panelWidth + gapX;
    const height = top + rows * panelHeightUsed + (rows - 1) * gapY + 46;
    const panelMarkup = panels
        .map((panel, panelIndex) => {
            const col = panelIndex % columns;
            const rowIndex = Math.floor(panelIndex / columns);
            const px = marginX + col * (panelWidth + gapX);
            const py = top + rowIndex * (panelHeightUsed + gapY);
            const maxRatio = Math.max(1.01, ...panel.rows.map(row => row.ratio));
            const logMax = Math.log2(maxRatio);
            const barLeft = px + 108;
            const barWidth = panelWidth - 108 - 74;
            const ranked = [...panel.rows].sort((a, b) => a.ratio - b.ratio);
            const rowMarkup = ranked
                .map((row, index) => {
                    const y = py + 52 + index * 24;
                    const length =
                        row.ratio <= 1.0001
                            ? 5
                            : Math.max(6, (Math.log2(row.ratio) / (logMax || 1)) * barWidth);
                    const isBest = index === 0;
                    const tone: CrownTone | undefined =
                        index === 0
                            ? 'gold'
                            : index === 1
                              ? 'silver'
                              : index === 2
                                ? 'bronze'
                                : undefined;
                    const color = isBest ? 'url(#barGold)' : colorOf(row.id, index);
                    return `<text x="${px + 16}" y="${y + 14}" fill="${isBest ? '#fde68a' : TEXT}" font-size="12" font-weight="${isBest ? 700 : 500}">${escapeXml(SHORT_TITLES[row.id] ?? row.title)}</text>
            ${tone ? crownMarkup(px + 82, y + 2, 15, tone) : ''}
            ${bar(barLeft, y + 3, length, 16, color, 4)}
            <text x="${barLeft + length + 8}" y="${y + 15}" fill="${isBest ? '#fde68a' : MUTED}" font-size="11.5" font-weight="${isBest ? 700 : 500}">${row.ratio.toFixed(2)}x <tspan fill="${MUTED}" font-weight="400">· ${escapeXml(row.detail)}</tspan></text>`;
                })
                .join('\n');
            const ticks =
                maxRatio > 1.01
                    ? [1, 2, 5, 10, 20, 50]
                          .filter(tick => tick <= maxRatio * 1.05)
                          .map(tick => {
                              const x = barLeft + (Math.log2(tick) / logMax) * barWidth;
                              return `<line x1="${x.toFixed(1)}" y1="${py + 46}" x2="${x.toFixed(1)}" y2="${py + panelHeightUsed - 16}" stroke="${GRID}" stroke-width="1"/>
                  <text x="${x.toFixed(1)}" y="${py + panelHeightUsed - 3}" text-anchor="middle" fill="${MUTED}" font-size="10">${tick}x</text>`;
                          })
                          .join('')
                    : '';
            return `<g>
        <rect x="${px}" y="${py}" width="${panelWidth}" height="${panelHeightUsed}" rx="13" fill="${CARD}" stroke="${CARD_BORDER}"/>
        <text x="${px + 16}" y="${py + 25}" fill="${TEXT}" font-size="14" font-weight="700">${escapeXml(panel.title)}</text>
        <text x="${px + panelWidth - 16}" y="${py + 25}" text-anchor="end" fill="${MUTED}" font-size="10.5">median ratio vs fastest · log scale</text>
        ${ticks}
        ${rowMarkup}
      </g>`;
        })
        .join('\n');
    return `<svg xmlns="http://www.w3.org/2000/svg" width="${width}" height="${height}" viewBox="0 0 ${width} ${height}" role="img">
  ${defs()}
  <rect width="${width}" height="${height}" rx="18" fill="${BG}"/>
  <rect x="1" y="1" width="${width - 2}" height="${height - 2}" rx="17" fill="none" stroke="${CARD_BORDER}"/>
  <text x="34" y="42" fill="${TEXT}" font-family="${FONT}" font-size="25" font-weight="700">${escapeXml(title)}</text>
  <text x="34" y="68" fill="${MUTED}" font-family="${FONT}" font-size="13">${escapeXml(subtitle)}</text>
  <text x="34" y="87" fill="${MUTED}" font-family="${FONT}" font-size="11.5" opacity="0.85">Gold/silver/bronze crowns = top three in that panel · exact median time shown after the ratio</text>
  <g font-family="${FONT}">
    ${panelMarkup}
  </g>
  <text x="34" y="${height - 16}" fill="${MUTED}" font-family="${FONT}" font-size="11" opacity="0.75">${escapeXml(footer)}</text>
</svg>
`;
}

function overallMetricsSvg(): string {
    const overall = data.overall;
    if (!overall) throw new Error('no overall data');
    const panels = METRICS.map(metric => ({
        title: metric.label,
        rows: overall.sdks
            .map(row => {
                const stat = row.metrics[metric.key];
                return stat
                    ? {
                          id: row.id,
                          title: row.title,
                          ratio: stat.slowdownRatio,
                          detail: formatDuration(stat.medianMs),
                      }
                    : undefined;
            })
            .filter(
                (row): row is { id: string; title: string; ratio: number; detail: string } => !!row
            )
            .sort((a, b) => a.ratio - b.ratio),
    }));
    return smallMultiples(
        'Overall comparison by operation',
        `Median across ${overall.scenarios.length} completed scenarios per SDK; each bar is that median relative to the fastest SDK for the operation.`,
        panels,
        `Generated from osbTK benchmarks · ${data.machine}`
    );
}

function medianOf(values: number[]): number {
    const sorted = [...values].sort((a, b) => a - b);
    const mid = Math.floor(sorted.length / 2);
    return sorted.length % 2 === 1 ? sorted[mid]! : (sorted[mid - 1]! + sorted[mid]!) / 2;
}

function datasetMetricsSvg(): string {
    const overall = data.overall;
    if (!overall) throw new Error('no overall data');
    const scenarioIds = new Set(overall.scenarios);
    const scenarios = data.scenarios.filter(scenario => scenarioIds.has(scenario.id));
    const order = new Map(overall.sdks.map((row, index) => [row.id, index]));
    const panels = scenarios.map(scenario => {
        const sdks = Object.keys(scenario.results).sort(
            (a, b) => (order.get(a) ?? 99) - (order.get(b) ?? 99)
        );
        const ratios = new Map<string, number[]>();
        for (const metric of METRICS) {
            const values = sdks
                .map(id => ({ id, value: scenario.results[id]?.[metric.key] }))
                .filter(
                    (entry): entry is { id: string; value: number } =>
                        typeof entry.value === 'number'
                );
            if (!values.length) continue;
            const best = Math.min(...values.map(entry => entry.value));
            if (!(best > 0)) continue;
            for (const entry of values) {
                const list = ratios.get(entry.id) ?? [];
                list.push(entry.value / best);
                ratios.set(entry.id, list);
            }
        }
        const rows = sdks
            .map(id => {
                const values = ratios.get(id) ?? [];
                const overallRatio = values.length ? medianOf(values) : Number.POSITIVE_INFINITY;
                const detail = values.length ? `median of ${values.length} ops` : '';
                const title = overall.sdks.find(row => row.id === id)?.title ?? id;
                return { id, title, ratio: overallRatio, detail };
            })
            .filter(row => Number.isFinite(row.ratio))
            .sort((a, b) => a.ratio - b.ratio);
        return {
            title: `${scenario.name}${scenario.commands ? ` · ${scenario.commands.toLocaleString('en-US')} commands` : ''}`,
            rows,
        };
    });
    return smallMultiples(
        'Overall comparison by dataset',
        'For each benchmark dataset, the median of an SDK’s six operation ratios within that dataset (1.00x = fastest in every operation).',
        panels,
        `Generated from osbTK benchmarks · ${data.machine}`
    );
}

const outDirDocs = join(root, 'docs', 'public', 'benchmark-charts');
const outDirArtifacts = join(root, 'artifacts', 'charts');
mkdirSync(outDirDocs, { recursive: true });
mkdirSync(outDirArtifacts, { recursive: true });

const files: Record<string, string> = {
    'overall.svg': overallSvg(),
    'overall-metrics.svg': overallMetricsSvg(),
    'overall-datasets.svg': datasetMetricsSvg(),
};
for (const [name, content] of Object.entries(files)) {
    const docsPath = join(outDirDocs, name);
    writeFileSync(docsPath, content, 'utf8');
    copyFileSync(docsPath, join(outDirArtifacts, name));
    console.log(`wrote ${docsPath} (${content.length} bytes)`);
}
