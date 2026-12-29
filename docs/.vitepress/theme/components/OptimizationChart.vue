<script setup lang="ts">
// Optimization benchmark charts: the shrinking effect of each optimization
// option, or the per-SDK time it takes. Usage in markdown:
//   <OptimizationChart />
//   <OptimizationChart mode="time" />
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

import { benchmarks, duration, themeColors } from '../benchmarks';

ChartJS.register(BarElement, CategoryScale, LinearScale, Legend, Tooltip);

const props = defineProps<{ mode?: 'savings' | 'time' }>();
const { isDark } = useData();

const optimization = computed(() => benchmarks.optimization);
const profiles = computed(() => optimization.value?.profiles ?? []);
const sdks = computed(() =>
    benchmarks.sdks.filter(sdk =>
        profiles.value.some(profile => profile.times[sdk.id] !== undefined)
    )
);
const isTime = computed(() => props.mode === 'time');

const chartData = computed<ChartData<'bar'>>(() => {
    const labels = profiles.value.map(profile => profile.label);
    if (isTime.value) {
        return {
            labels,
            datasets: sdks.value.map((sdk, index) => ({
                label: sdk.title,
                data: profiles.value.map(profile => profile.times[sdk.id] ?? 0),
                backgroundColor: [
                    '#8b5cf6',
                    '#3b82f6',
                    '#f59e0b',
                    '#10b981',
                    '#ec4899',
                    '#0ea5e9',
                    '#f97316',
                ][index % 7],
            })),
        };
    }
    return {
        labels,
        datasets: [
            {
                label: 'Commands removed (%)',
                data: profiles.value.map(profile =>
                    profile.commandsBefore === 0
                        ? 0
                        : +(
                              ((profile.commandsBefore - profile.commandsAfter) /
                                  profile.commandsBefore) *
                              100
                          ).toFixed(1)
                ),
                backgroundColor: '#10b981',
            },
            {
                label: 'Size removed (%)',
                data: profiles.value.map(profile =>
                    profile.bytesBefore === 0
                        ? 0
                        : +(
                              ((profile.bytesBefore - profile.bytesAfter) / profile.bytesBefore) *
                              100
                          ).toFixed(1)
                ),
                backgroundColor: '#ec4899',
            },
        ],
    };
});

const chartOptions = computed<ChartOptions<'bar'>>(() => {
    const colors = themeColors(isDark.value);
    const format = (value: number) => (isTime.value ? duration(value) : `${value.toFixed(1)}%`);
    return {
        indexAxis: 'y',
        responsive: true,
        maintainAspectRatio: false,
        animation: false,
        color: colors.text,
        plugins: {
            legend: { labels: { color: colors.text } },
            tooltip: {
                callbacks: {
                    label: item =>
                        isTime.value
                            ? `${item.dataset.label}: ${format(item.parsed.x)}`
                            : `${item.dataset.label}: ${item.parsed.x.toFixed(1)}%`,
                },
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
    const bars = profiles.value.length * (isTime.value ? Math.max(1, sdks.value.length) : 2);
    return `${Math.max(160, 48 + bars * 14 + profiles.value.length * 10)}px`;
});
</script>

<template>
    <div v-if="profiles.length" class="optimization-chart" :style="{ height }">
        <ClientOnly>
            <Bar :data="chartData" :options="chartOptions" />
        </ClientOnly>
    </div>
</template>

<style scoped>
.optimization-chart {
    position: relative;
    margin: 16px 0 24px;
}
</style>
