<script setup lang="ts">
// One SDK's benchmark results across every scenario: a table with the ratio to
// the Rust SDK, and a chart. Usage in markdown: <BenchmarkResults sdk="go" />
import {
    BarElement,
    CategoryScale,
    Chart as ChartJS,
    Legend,
    LogarithmicScale,
    Tooltip,
    type ChartData,
    type ChartOptions,
} from 'chart.js';
import { useData, withBase } from 'vitepress';
import { computed } from 'vue';
import { Bar } from 'vue-chartjs';

import { OPERATIONS, benchmarks, duration, themeColors } from '../benchmarks';

ChartJS.register(BarElement, CategoryScale, LogarithmicScale, Legend, Tooltip);

const props = defineProps<{ sdk: string }>();
const { isDark } = useData();

const title = computed(() => benchmarks.sdks.find(sdk => sdk.id === props.sdk)?.title ?? props.sdk);
const scenarios = computed(() => benchmarks.scenarios.filter(item => props.sdk in item.results));
const operations = computed(() =>
    OPERATIONS.filter(op =>
        scenarios.value.some(item => item.results[props.sdk]?.[op.key] !== undefined)
    )
);
const transport = computed(() => benchmarks.transport[props.sdk]);

function cell(scenarioIndex: number, key: (typeof OPERATIONS)[number]['key']): string {
    const item = scenarios.value[scenarioIndex]!;
    const value = item.results[props.sdk]?.[key];
    if (value === undefined) return '—';
    const base = props.sdk === 'rust' ? undefined : item.results.rust?.[key];
    return base ? `${duration(value)} (${(value / base).toFixed(2)}×)` : duration(value);
}

const chartData = computed<ChartData<'bar'>>(() => ({
    labels: scenarios.value.map(item => item.name),
    datasets: operations.value.map(op => ({
        label: op.label,
        data: scenarios.value.map(item => item.results[props.sdk]?.[op.key] ?? 0),
        backgroundColor: op.color,
    })),
}));

const chartOptions = computed<ChartOptions<'bar'>>(() => {
    const colors = themeColors(isDark.value);
    return {
        indexAxis: 'y',
        responsive: true,
        maintainAspectRatio: false,
        animation: false,
        color: colors.text,
        plugins: {
            legend: { labels: { color: colors.text } },
            tooltip: {
                callbacks: { label: item => `${item.dataset.label}: ${duration(item.parsed.x)}` },
            },
        },
        scales: {
            // Scenarios span milliseconds to minutes, so the time axis is logarithmic.
            x: {
                type: 'logarithmic',
                grid: { color: colors.grid },
                ticks: { color: colors.muted, callback: value => duration(Number(value)) },
            },
            y: { grid: { display: false }, ticks: { color: colors.text } },
        },
    };
});

const height = computed(
    () => `${Math.max(180, 48 + scenarios.value.length * (operations.value.length * 14 + 10))}px`
);
</script>

<template>
    <div v-if="scenarios.length" class="benchmark-results">
        <p>
            {{ title }} on {{ benchmarks.machine
            }}<template v-if="transport !== undefined"
                >; one <code>Engine.version</code> call costs
                {{ transport.toFixed(2) }} µs</template
            >. The ratio is against the Rust SDK; all SDKs are compared on the
            <a :href="withBase('/benchmarks')">benchmarks page</a>.
        </p>
        <table>
            <thead>
                <tr>
                    <th>Storyboard</th>
                    <th>Commands</th>
                    <th v-for="op in operations" :key="op.key">
                        <code>{{ op.label }}</code>
                    </th>
                </tr>
            </thead>
            <tbody>
                <tr v-for="(item, index) in scenarios" :key="item.id">
                    <td>
                        <a v-if="item.link" :href="item.link" target="_blank" rel="noreferrer">{{
                            item.name
                        }}</a>
                        <template v-else>{{ item.name }}</template>
                    </td>
                    <td>{{ item.commands.toLocaleString('en-US') }}</td>
                    <td v-for="op in operations" :key="op.key">{{ cell(index, op.key) }}</td>
                </tr>
            </tbody>
        </table>
        <div class="chart" :style="{ height }">
            <ClientOnly>
                <Bar :data="chartData" :options="chartOptions" />
            </ClientOnly>
        </div>
    </div>
    <p v-else>No results yet: run <code>yarn bench --write</code> to measure this SDK.</p>
</template>

<style scoped>
.chart {
    position: relative;
    margin: 16px 0 24px;
}
</style>
