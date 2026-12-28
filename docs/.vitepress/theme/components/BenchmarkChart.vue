<script setup lang="ts">
// One benchmark chart: the per-call transport cost of every SDK, or the
// operation times of every SDK in one scenario. Usage in markdown:
//   <BenchmarkChart transport />
//   <BenchmarkChart scenario="medium" />
import {
    BarElement,
    CategoryScale,
    Chart as ChartJS,
    Legend,
    LinearScale,
    Tooltip,
    type ChartData,
    type ChartOptions,
} from 'chart.js';
import { useData } from 'vitepress';
import { computed } from 'vue';
import { Bar } from 'vue-chartjs';

import { OPERATIONS, benchmarks, duration, themeColors } from '../benchmarks';

ChartJS.register(BarElement, CategoryScale, LinearScale, Legend, Tooltip);

const props = defineProps<{ scenario?: string; transport?: boolean; io?: boolean }>();
const { isDark } = useData();

const scenario = computed(() => benchmarks.scenarios.find(item => item.id === props.scenario));
const sdks = computed(() =>
    benchmarks.sdks.filter(sdk =>
        props.transport ? sdk.id in benchmarks.transport : sdk.id in (scenario.value?.results ?? {})
    )
);

const chartData = computed<ChartData<'bar'>>(() => {
    const labels = sdks.value.map(sdk => sdk.title);
    if (props.transport) {
        return {
            labels,
            datasets: [
                {
                    label: 'Engine.version per call (µs)',
                    data: sdks.value.map(sdk => benchmarks.transport[sdk.id] ?? 0),
                    backgroundColor: '#8b5cf6',
                },
            ],
        };
    }
    const results = scenario.value?.results ?? {};
    if (props.io) {
        const definitions = [
            { context: 'native', key: 'writeMs', label: 'Native write', color: '#3b82f6' },
            { context: 'native', key: 'readMs', label: 'Native read', color: '#60a5fa' },
            { context: 'memory', key: 'writeMs', label: 'Memory write', color: '#10b981' },
            { context: 'memory', key: 'readMs', label: 'Memory read', color: '#34d399' },
        ] as const;
        return {
            labels,
            datasets: definitions
                .filter(definition =>
                    sdks.value.some(
                        sdk =>
                            results[sdk.id]?.io?.[definition.context]?.[definition.key] !==
                            undefined
                    )
                )
                .map(definition => ({
                    label: definition.label,
                    data: sdks.value.map(
                        sdk => results[sdk.id]?.io?.[definition.context]?.[definition.key] ?? 0
                    ),
                    backgroundColor: definition.color,
                })),
        };
    }
    return {
        labels,
        datasets: OPERATIONS.filter(op =>
            sdks.value.some(sdk => results[sdk.id]?.[op.key] !== undefined)
        ).map(op => ({
            label: op.label,
            data: sdks.value.map(sdk => results[sdk.id]?.[op.key] ?? 0),
            backgroundColor: op.color,
        })),
    };
});

const chartOptions = computed<ChartOptions<'bar'>>(() => {
    const colors = themeColors(isDark.value);
    const format = (value: number) =>
        props.transport ? `${value.toFixed(2)} µs` : duration(value);
    return {
        indexAxis: 'y',
        responsive: true,
        maintainAspectRatio: false,
        animation: false,
        color: colors.text,
        plugins: {
            legend: { display: !props.transport, labels: { color: colors.text } },
            tooltip: {
                callbacks: { label: item => `${item.dataset.label}: ${format(item.parsed.x)}` },
            },
        },
        scales: {
            x: {
                beginAtZero: true,
                grid: { color: colors.grid },
                ticks: { color: colors.muted, callback: value => format(Number(value)) },
            },
            y: { grid: { display: false }, ticks: { color: colors.text } },
        },
    };
});

const height = computed(() => {
    const bars =
        sdks.value.length * (props.transport ? 1 : Math.max(1, chartData.value.datasets.length));
    return `${Math.max(160, 48 + bars * 14 + sdks.value.length * 10)}px`;
});
</script>

<template>
    <div v-if="sdks.length" class="benchmark-chart" :style="{ height }">
        <ClientOnly>
            <Bar :data="chartData" :options="chartOptions" />
        </ClientOnly>
    </div>
</template>

<style scoped>
.benchmark-chart {
    position: relative;
    margin: 16px 0 24px;
}
</style>
